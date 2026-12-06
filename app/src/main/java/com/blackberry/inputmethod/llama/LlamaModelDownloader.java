package com.blackberry.inputmethod.llama;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * Not in the original app: downloads the language model of the llama.cpp engine. Runs only when
 * the user asks for it in the settings, over HTTPS only, and can be stopped and continued.
 *
 * It is a plain thread, not a service: the keyboard's process stays alive as long as it is the
 * current input method. If the process does end, the part already downloaded is kept and the
 * download continues from there when it is started again.
 */
public final class LlamaModelDownloader {
    private static final String TAG = "LlamaModelDownloader";
    private static final long SPACE_TO_KEEP_FREE = 64L << 20;
    private static final long NOTIFY_INTERVAL_MS = 500;

    public enum State { IDLE, DOWNLOADING, VERIFYING, FAILED }

    private static final LlamaModelDownloader sInstance = new LlamaModelDownloader();

    private final Handler mMainHandler = new Handler(Looper.getMainLooper());
    private final ArrayList<Runnable> mListeners = new ArrayList<>();
    private final Runnable mNotify = new Runnable() {
        @Override
        public void run() {
            for (Runnable listener : new ArrayList<>(LlamaModelDownloader.this.mListeners)) {
                listener.run();
            }
        }
    };
    private volatile State mState = State.IDLE;
    private volatile long mDone;
    private volatile long mTotal;
    private volatile String mError;
    private volatile boolean mCancelled;
    private volatile HttpURLConnection mConnection;
    private long mLastNotify;

    private LlamaModelDownloader() {
    }

    public static LlamaModelDownloader getInstance() {
        return sInstance;
    }

    public State getState() {
        return this.mState;
    }

    public boolean isRunning() {
        State state = this.mState;
        return state == State.DOWNLOADING || state == State.VERIFYING;
    }

    /** Bytes received so far, counting the part kept from an earlier attempt. */
    public long getDone() {
        return this.mDone;
    }

    /** Size of the whole file, or 0 while unknown. */
    public long getTotal() {
        return this.mTotal;
    }

    /** Why the last download failed, for display. */
    public String getError() {
        return this.mError;
    }

    /** Listeners run on the main thread whenever the state or the progress changes. */
    public void addListener(Runnable listener) {
        this.mListeners.add(listener);
    }

    public void removeListener(Runnable listener) {
        this.mListeners.remove(listener);
    }

    /** Whether an address may be downloaded from: HTTPS only, so the file cannot be altered in transit. */
    public static boolean isAcceptableUrl(String url) {
        return url != null && url.regionMatches(true, 0, "https://", 0, 8) && url.length() > 12 && url.indexOf(' ') < 0;
    }

    public synchronized void start(Context context, final String url) {
        if (isRunning()) {
            return;
        }
        final Context appContext = context.getApplicationContext();
        this.mCancelled = false;
        this.mError = null;
        this.mDone = 0;
        this.mTotal = 0;
        this.mState = State.DOWNLOADING;
        notifyListeners(true);
        Thread thread = new Thread("llama-model-download") {
            @Override
            public void run() {
                String error;
                try {
                    error = download(appContext, url);
                } catch (IOException | RuntimeException e) {
                    // Stopping the download closes the connection, which ends up here too.
                    if (LlamaModelDownloader.this.mCancelled) {
                        error = null;
                    } else {
                        Log.w(TAG, "Download failed", e);
                        error = describe(e);
                    }
                }
                LlamaModelDownloader.this.mConnection = null;
                LlamaModelDownloader.this.mError = error;
                LlamaModelDownloader.this.mState = error == null ? LlamaModelDownloader.State.IDLE : LlamaModelDownloader.State.FAILED;
                notifyListeners(true);
                if (error == null && !LlamaModelDownloader.this.mCancelled) {
                    LlamaEngine.getInstance().onModelChanged();
                }
            }
        };
        thread.setPriority(Thread.MIN_PRIORITY);
        thread.start();
    }

    /** Stops a running download. What was received is kept for the next start. */
    public void cancel() {
        this.mCancelled = true;
        final HttpURLConnection connection = this.mConnection;
        if (connection != null) {
            // Closing the connection unblocks a read that is waiting for the network.
            new Thread("llama-model-download-cancel") {
                @Override
                public void run() {
                    connection.disconnect();
                }
            }.start();
        }
    }

    private static String describe(Exception e) {
        String message = e.getMessage();
        return message == null || message.isEmpty() ? e.getClass().getSimpleName() : message;
    }

    private void notifyListeners(boolean now) {
        long time = System.currentTimeMillis();
        if (!now && time - this.mLastNotify < NOTIFY_INTERVAL_MS) {
            return;
        }
        this.mLastNotify = time;
        this.mMainHandler.removeCallbacks(this.mNotify);
        this.mMainHandler.post(this.mNotify);
    }

    /** Returns null when the model is installed or the download was stopped, otherwise the error. */
    private String download(Context context, String url) throws IOException {
        if (!isAcceptableUrl(url)) {
            return "The address must start with https://";
        }
        File part = LlamaModel.partFile(context);
        // A part left by a download from another address is of no use.
        if (!url.equals(LlamaModel.readSource(part))) {
            LlamaModel.deleteWithSource(part);
        }
        long have = part.isFile() ? part.length() : 0;
        LlamaModel.writeSource(part, url);

        final String fileUrl = resolve(url);
        HttpURLConnection connection = (HttpURLConnection) new URL(fileUrl).openConnection();
        this.mConnection = connection;
        try {
            connection.setConnectTimeout(20000);
            connection.setReadTimeout(30000);
            connection.setInstanceFollowRedirects(true);
            connection.setRequestProperty("User-Agent", "bbkeyboard");
            connection.setRequestProperty("Accept-Encoding", "identity");
            if (have > 0) {
                connection.setRequestProperty("Range", "bytes=" + have + "-");
            }
            int code = connection.getResponseCode();
            if (!"https".equalsIgnoreCase(connection.getURL().getProtocol())) {
                return "The server redirected to an address that is not HTTPS";
            }
            if (code == 416 && have > 0) {
                // The part is already as long as the file (or longer): check it below, or start again.
                connection.disconnect();
                this.mDone = have;
                this.mTotal = have;
            } else if (code == HttpURLConnection.HTTP_OK || code == HttpURLConnection.HTTP_PARTIAL) {
                if (code == HttpURLConnection.HTTP_OK) {
                    have = 0;  // the server sends the whole file again
                }
                long length = -1;
                try {
                    length = Long.parseLong(connection.getHeaderField("Content-Length"));
                } catch (NumberFormatException e) {
                    // unknown size
                }
                this.mDone = have;
                this.mTotal = length >= 0 ? have + length : 0;
                if (length >= 0 && LlamaModel.directory(context).getUsableSpace() < length + SPACE_TO_KEEP_FREE) {
                    return String.format(Locale.US, "Not enough free storage: %d MB needed", (length + SPACE_TO_KEEP_FREE) >> 20);
                }
                try (InputStream in = connection.getInputStream(); FileOutputStream out = new FileOutputStream(part, have > 0)) {
                    byte[] buffer = new byte[1 << 16];
                    int n;
                    while ((n = in.read(buffer)) >= 0) {
                        if (this.mCancelled) {
                            return null;
                        }
                        out.write(buffer, 0, n);
                        this.mDone += n;
                        notifyListeners(false);
                    }
                }
                if (this.mCancelled) {
                    return null;
                }
                if (length >= 0 && part.length() != have + length) {
                    return "The connection was lost";
                }
            } else {
                return "The server answered with error " + code;
            }
        } finally {
            connection.disconnect();
        }

        this.mState = State.VERIFYING;
        notifyListeners(true);
        String problem = verify(part, fileUrl);
        if (problem != null) {
            LlamaModel.deleteWithSource(part);
            return problem;
        }
        if (!LlamaModel.install(context, url)) {
            return "The file could not be stored";
        }
        return null;
    }

    /**
     * Accepts the address of a model's page on Hugging Face in place of the address of the file:
     * a file view (".../blob/main/x.gguf") becomes the download address of that file, and a model
     * page ("huggingface.co/owner/model") the address of the GGUF file it holds.
     */
    private static String resolve(String url) throws IOException {
        URL parsed = new URL(url);
        if (!"huggingface.co".equalsIgnoreCase(parsed.getHost())) {
            return url;
        }
        String[] parts = parsed.getPath().split("/");  // "", owner, model, ...
        if (parts.length < 3) {
            return url;
        }
        String base = "https://huggingface.co/" + parts[1] + "/" + parts[2];
        if (parts.length > 5 && "blob".equals(parts[3])) {
            return base + "/resolve" + parsed.getPath().substring(("/" + parts[1] + "/" + parts[2] + "/blob").length());
        }
        if (parts.length != 3 && !(parts.length == 5 && "tree".equals(parts[3]))) {
            return url;
        }
        HttpURLConnection connection = (HttpURLConnection) new URL("https://huggingface.co/api/models/" + parts[1] + "/" + parts[2]).openConnection();
        try {
            connection.setConnectTimeout(20000);
            connection.setReadTimeout(30000);
            connection.setRequestProperty("User-Agent", "bbkeyboard");
            if (connection.getResponseCode() != HttpURLConnection.HTTP_OK) {
                throw new IOException("The model page was not found");
            }
            ByteArrayOutputStream text = new ByteArrayOutputStream();
            try (InputStream in = connection.getInputStream()) {
                byte[] buffer = new byte[8192];
                int n;
                while ((n = in.read(buffer)) >= 0 && text.size() < (4 << 20)) {
                    text.write(buffer, 0, n);
                }
            }
            JSONArray files = new JSONObject(text.toString("UTF-8")).optJSONArray("siblings");
            String found = null;
            for (int i = 0; files != null && i < files.length(); i++) {
                String name = files.getJSONObject(i).optString("rfilename");
                // A page can also hold the image half of a model ("mmproj"), which is not wanted.
                if (name.toLowerCase(Locale.ROOT).endsWith(".gguf") && !name.toLowerCase(Locale.ROOT).contains("mmproj") && found == null) {
                    found = name;
                }
            }
            if (found == null) {
                throw new IOException("The model page has no GGUF file");
            }
            return base + "/resolve/main/" + found;
        } catch (JSONException e) {
            throw new IOException("The model page could not be read");
        } finally {
            connection.disconnect();
        }
    }

    /** A model must be a GGUF file; the default model must also be exactly the expected file. */
    private static String verify(File file, String url) throws IOException {
        byte[] magic = new byte[4];
        MessageDigest digest = null;
        if (LlamaModel.DEFAULT_URL.equals(url)) {
            try {
                digest = MessageDigest.getInstance("SHA-256");
            } catch (java.security.NoSuchAlgorithmException e) {
                throw new IOException(e);
            }
        }
        try (FileInputStream in = new FileInputStream(file)) {
            if (in.read(magic) != 4 || magic[0] != 'G' || magic[1] != 'G' || magic[2] != 'U' || magic[3] != 'F') {
                return "The file is not a GGUF model";
            }
            if (digest != null) {
                digest.update(magic);
                byte[] buffer = new byte[1 << 16];
                int n;
                while ((n = in.read(buffer)) >= 0) {
                    digest.update(buffer, 0, n);
                }
            }
        }
        if (digest != null) {
            StringBuilder hex = new StringBuilder();
            for (byte b : digest.digest()) {
                hex.append(String.format(Locale.US, "%02x", b & 0xff));
            }
            if (!LlamaModel.DEFAULT_SHA256.contentEquals(hex)) {
                return "The downloaded file is damaged (checksum mismatch)";
            }
        }
        return null;
    }
}

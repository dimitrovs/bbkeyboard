package com.blackberry.inputmethod.llama;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/**
 * Not in the original app: where the language model of the llama.cpp engine is kept. One model at
 * a time, in the keyboard's private storage (outside backups), with a note of where it came from.
 */
public final class LlamaModel {
    /** Preference: which engine predicts words, {@link #ENGINE_NUANCE} or {@link #ENGINE_LLAMA}. */
    public static final String PREF_ENGINE = "pref_prediction_engine";
    public static final String ENGINE_NUANCE = "nuance";
    public static final String ENGINE_LLAMA = "llama";
    /** Preference: the address the model is downloaded from. */
    public static final String PREF_MODEL_URL = "pref_llama_model_url";

    public static final String DEFAULT_URL = "https://huggingface.co/diodel/Qwen3.5-0.8B-Q4_K_M-GGUF/resolve/main/qwen3.5-0.8b-Q4_K_M.gguf";
    /** Size and SHA-256 of the file at {@link #DEFAULT_URL}; a download from there must match. */
    public static final long DEFAULT_SIZE = 529297312L;
    static final String DEFAULT_SHA256 = "fb89581c3863314f6e6e1810f11b0bbb30a07315e7b1229a5c7db10fb0100ca6";

    private LlamaModel() {
    }

    public static boolean isLlamaSelected(SharedPreferences prefs) {
        return ENGINE_LLAMA.equals(prefs.getString(PREF_ENGINE, ENGINE_NUANCE));
    }

    public static String getUrl(SharedPreferences prefs) {
        String url = prefs.getString(PREF_MODEL_URL, null);
        return TextUtils.isEmpty(url) ? DEFAULT_URL : url.trim();
    }

    static File directory(Context context) {
        File directory = new File(context.getNoBackupFilesDir(), "llama");
        directory.mkdirs();
        return directory;
    }

    public static File file(Context context) {
        return new File(directory(context), "model.gguf");
    }

    static File partFile(Context context) {
        return new File(directory(context), "model.gguf.part");
    }

    private static File sourceFile(File model) {
        return new File(model.getPath() + ".source");
    }

    public static boolean isInstalled(Context context) {
        return file(context).isFile();
    }

    public static long partSize(Context context) {
        return partFile(context).length();
    }

    /** The address the installed model was downloaded from, or null. */
    public static String installedSource(Context context) {
        return readSource(file(context));
    }

    /** The last part of an address: the file name shown to the user. */
    public static String displayName(String url) {
        if (url == null) {
            return "";
        }
        String path = url;
        int query = path.indexOf('?');
        if (query >= 0) {
            path = path.substring(0, query);
        }
        return path.substring(path.lastIndexOf('/') + 1);
    }

    static String readSource(File model) {
        File source = sourceFile(model);
        if (!source.isFile() || source.length() > 4096) {
            return null;
        }
        try (FileInputStream in = new FileInputStream(source)) {
            byte[] bytes = new byte[(int) source.length()];
            int read = 0;
            while (read < bytes.length) {
                int n = in.read(bytes, read, bytes.length - read);
                if (n < 0) {
                    break;
                }
                read += n;
            }
            return new String(bytes, 0, read, StandardCharsets.UTF_8);
        } catch (IOException e) {
            return null;
        }
    }

    static void writeSource(File model, String url) throws IOException {
        try (FileOutputStream out = new FileOutputStream(sourceFile(model))) {
            out.write(url.getBytes(StandardCharsets.UTF_8));
        }
    }

    static void deleteWithSource(File model) {
        model.delete();
        sourceFile(model).delete();
    }

    /** Moves a finished download into place. */
    static boolean install(Context context, String url) {
        File part = partFile(context);
        File model = file(context);
        deleteWithSource(model);
        if (!part.renameTo(model)) {
            return false;
        }
        sourceFile(part).delete();
        try {
            writeSource(model, url);
        } catch (IOException e) {
            // Only the label in the settings is lost.
        }
        return true;
    }

    /** Removes the installed model and any unfinished download. */
    public static void delete(Context context) {
        deleteWithSource(file(context));
        deleteWithSource(partFile(context));
    }
}

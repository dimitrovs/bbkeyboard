package com.blackberry.basl;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import com.google.common.base.Preconditions;
import com.google.common.io.ByteStreams;
import com.google.common.io.CharStreams;
import com.google.common.io.Files;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.attribute.PosixFilePermissions;

/* JADX INFO: loaded from: classes.dex */
public final class FileUtils {
    private static final byte[] EMPTY_BLOB = new byte[0];

    private FileUtils() {
    }

    static String readAndroidAssetToString(Context context, String str) throws IOException {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(str);
        Preconditions.checkArgument(!str.isEmpty(), "filepath must not be empty");
        InputStream inputStreamOpen = context.getResources().getAssets().open(str);
        Throwable th = null;
        try {
            String string = CharStreams.toString(new InputStreamReader(inputStreamOpen, StandardCharsets.UTF_8));
            if (inputStreamOpen != null) {
                inputStreamOpen.close();
            }
            return string;
        } catch (Throwable th2) {
            if (inputStreamOpen != null) {
                if (th != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                } else {
                    inputStreamOpen.close();
                }
            }
            throw th2;
        }
    }

    static byte[] readContentFromUri(Context context, Uri uri) throws IOException {
        try (InputStream inputStream = context.getContentResolver().openInputStream(uri)) {
            return ByteStreams.toByteArray(inputStream);
        }
    }

    static String readFileToString(String str) throws IOException {
        Preconditions.checkNotNull(str);
        Preconditions.checkArgument(!str.isEmpty(), "filename must not be empty");
        return Files.toString(new File(str), Charset.defaultCharset());
    }

    static void writeStringToFile(String str, String str2, File file) throws IOException {
        File fileCreateTempFile;
        Preconditions.checkNotNull(str);
        Preconditions.checkArgument(!str.isEmpty(), "filename must not be empty");
        Preconditions.checkNotNull(str2);
        Preconditions.checkNotNull(file);
        if (Build.VERSION.SDK_INT >= 26) {
            fileCreateTempFile = java.nio.file.Files.createTempFile(file.toPath(), str, "tmp", PosixFilePermissions.asFileAttribute(PosixFilePermissions.fromString("rw-------"))).toFile();
        } else {
            fileCreateTempFile = File.createTempFile(str, "tmp", file);
        }
        Files.write(str2, fileCreateTempFile, Charset.defaultCharset());
        File file2 = new File(file, str);
        if (fileCreateTempFile.renameTo(file2)) {
            return;
        }
        throw new IOException("Error trying to rename file " + fileCreateTempFile + " to " + file2);
    }

    static void copyFolder(File file, File file2) throws IOException {
        Preconditions.checkNotNull(file);
        Preconditions.checkNotNull(file2);
        Preconditions.checkArgument(file.exists(), "source folder must exist");
        org.apache.commons.io.FileUtils.copyDirectory(file, file2);
    }

    public static void exportFilesFromAppInternalStorage(Context context, File file) throws IOException {
        Preconditions.checkNotNull(context);
        copyFolder(context.getFilesDir(), file);
    }
}

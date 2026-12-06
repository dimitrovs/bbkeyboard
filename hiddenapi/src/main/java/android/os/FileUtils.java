package android.os;

import java.io.File;
import java.io.InputStream;

/** Compile-time stub of the platform class (hidden before API 29; these methods are still hidden). */
public class FileUtils {
    public static int setPermissions(File path, int mode, int uid, int gid) {
        throw new RuntimeException("Stub!");
    }

    public static boolean copyToFile(InputStream inputStream, File destFile) {
        throw new RuntimeException("Stub!");
    }
}

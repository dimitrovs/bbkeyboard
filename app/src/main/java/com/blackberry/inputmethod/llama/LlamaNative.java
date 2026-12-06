package com.blackberry.inputmethod.llama;

import android.util.Log;

/**
 * Not in the original app: the native side of the llama.cpp prediction engine (libbbllama.so,
 * sources in app/src/main/cpp). Text is passed as UTF-8 bytes.
 */
final class LlamaNative {
    private static final String TAG = "LlamaNative";
    private static final boolean sAvailable;

    static {
        boolean available = false;
        try {
            System.loadLibrary("bbllama");
            available = true;
        } catch (UnsatisfiedLinkError e) {
            Log.e(TAG, "The llama.cpp engine is not available on this device", e);
        }
        sAvailable = available;
    }

    private LlamaNative() {
    }

    static boolean isAvailable() {
        return sAvailable;
    }

    /** Loads a GGUF model, replacing the one loaded before. Returns null, or why it failed. */
    static native byte[] load(byte[] path, int threads);

    static native void unload();

    /** Makes a running {@link #complete} return early. Safe from any thread. */
    static native void cancel();

    /**
     * The most likely words after {@code context} that start with {@code prefix}, best first, one
     * per line as "word TAB score TAB errors".
     */
    static native byte[] complete(byte[] context, byte[] language, byte[] prefix, int maxEdits, int limit, int budgetMs);
}

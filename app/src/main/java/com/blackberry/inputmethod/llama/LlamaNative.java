package com.blackberry.inputmethod.llama;

import android.util.Log;

/**
 * Not in the original app: the native side of the llama.cpp prediction engine (sources in
 * app/src/main/cpp, built into libbbllama.so). The model runs on the CPU. Text is passed as UTF-8
 * bytes.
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
    static synchronized byte[] load(byte[] path, int threads) {
        nUnload();
        return nLoad(path, threads);
    }

    static synchronized void unload() {
        nUnload();
    }

    /**
     * The most likely words after {@code context} that start with {@code prefix}, best first, one
     * per line as "word TAB score". Null if llama.cpp failed.
     */
    static byte[] complete(byte[] context, byte[] language, byte[] prefix, int limit) {
        return nComplete(context, language, prefix, limit);
    }

    /** Where the letter keys are: letters[i] is centred at (centres[2i], centres[2i+1]). */
    static void setKeys(int[] letters, float[] centres, float keyWidth) {
        nSetKeys(letters, centres, keyWidth);
    }

    /** Loads the swipe network (the contents of swipe-model.bin). False if it is not one. */
    static boolean loadSwipeModel(byte[] data) {
        return nLoadSwipeModel(data);
    }

    /**
     * The words a swipe through {@code points} (x0, y0, t0, x1, y1, t1, ...; t in milliseconds)
     * means, as {@link #complete}.
     * Words of two tokens only once the swipe is {@code finished}.
     */
    static byte[] swipe(byte[] context, byte[] language, float[] points, boolean finished, int limit) {
        return nSwipe(context, language, points, finished, limit);
    }

    private static native byte[] nLoad(byte[] path, int threads);

    private static native boolean nLoadSwipeModel(byte[] data);

    private static native void nSetKeys(int[] letters, float[] centres, float keyWidth);

    private static native byte[] nSwipe(byte[] context, byte[] language, float[] points, boolean finished, int limit);

    private static native void nUnload();

    private static native byte[] nComplete(byte[] context, byte[] language, byte[] prefix, int limit);
}

package com.blackberry.inputmethod.llama;

import android.os.Build;
import android.util.Log;

/**
 * Not in the original app: libbbllama_npu.so, the build of the prediction engine that can run the
 * model on the neural processor of a Snapdragon chip (llama.cpp's Hexagon back end; built by
 * llamanpu/build.sh from the same sources as libbbllama.so, and absent from the app if that was not run).
 * The library is loaded only when the user has chosen that processor. Use it through
 * {@link LlamaNative}.
 */
final class LlamaNativeNpu {
    /** The library is built for Android 13 and later; the chips it supports came with that. */
    static final int MIN_SDK = 33;

    private static final String TAG = "LlamaNativeNpu";
    private static Boolean sLoaded;

    private LlamaNativeNpu() {
    }

    static synchronized boolean ensureLoaded() {
        if (sLoaded == null) {
            boolean loaded = false;
            if (Build.VERSION.SDK_INT >= MIN_SDK) {
                try {
                    System.loadLibrary("bbllama_npu");
                    loaded = true;
                } catch (UnsatisfiedLinkError e) {
                    Log.w(TAG, "The engine for the neural processor could not be loaded: the model stays on the CPU", e);
                }
            }
            sLoaded = loaded;
        }
        return sLoaded;
    }

    static native byte[] nLoad(byte[] path, int threads, boolean accelerate);

    static native byte[] nDevice();

    static native void nUnload();

    static native void nCancel();

    static native byte[] nComplete(byte[] context, byte[] language, byte[] prefix, int maxEdits, int limit, int budgetMs);

    static native byte[] nPhrases(byte[] context, byte[] language, byte[] prefix, int count, int maxWords, int budgetMs);
}

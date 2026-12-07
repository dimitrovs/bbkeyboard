package com.blackberry.inputmethod.llama;

import android.os.Build;
import android.util.Log;

/**
 * Not in the original app: libbbllama_gpu.so, the build of the prediction engine that can run the
 * model on the graphics processor through Vulkan (module llamagpu, same sources as libbbllama.so).
 * The library is loaded only when the user has chosen that processor. Use it through
 * {@link LlamaNative}.
 */
final class LlamaNativeGpu {
    /** The library is built for Android 9 and later. */
    static final int MIN_SDK = 28;

    private static final String TAG = "LlamaNativeGpu";
    private static Boolean sLoaded;

    private LlamaNativeGpu() {
    }

    static synchronized boolean ensureLoaded() {
        if (sLoaded == null) {
            boolean loaded = false;
            if (Build.VERSION.SDK_INT >= MIN_SDK) {
                try {
                    System.loadLibrary("bbllama_gpu");
                    loaded = true;
                } catch (UnsatisfiedLinkError e) {
                    Log.w(TAG, "No Vulkan on this device: the model stays on the CPU", e);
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

package com.blackberry.inputmethod.llama;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import java.io.File;
import java.nio.charset.StandardCharsets;

/**
 * Not in the original app: the native side of the llama.cpp prediction engine (sources in
 * app/src/main/cpp). Text is passed as UTF-8 bytes.
 *
 * There are up to three builds of it, each with its own copy of llama.cpp:
 * libbbllama.so, bound to this class, runs the model on the CPU and works on every arm64 device;
 * libbbllama_gpu.so ({@link LlamaNativeGpu}) adds llama.cpp's Vulkan back end, for graphics
 * processors; libbbllama_npu.so ({@link LlamaNativeNpu}) adds its Hexagon back end, for the
 * neural processor of Snapdragon chips, and is only in the app if it was built (llamanpu/build.sh).
 * The last two are loaded only when the user has chosen that processor. The methods here go to
 * whichever library holds the model.
 */
final class LlamaNative {
    static final int CPU = 0;
    static final int GPU = 1;
    static final int NPU = 2;

    private static final String TAG = "LlamaNative";
    private static final boolean sAvailable;
    private static volatile int sProcessor = CPU;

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

    /** Whether running the model on this kind of processor can be tried on this device at all. */
    static boolean isSupported(Context context, int processor) {
        if (!sAvailable) {
            return false;
        }
        switch (processor) {
            case GPU:
                return Build.VERSION.SDK_INT >= LlamaNativeGpu.MIN_SDK;
            case NPU:
                // Only on Qualcomm chips (their library for talking to the processor is there),
                // and only if this build of the app includes the engine for it.
                return Build.VERSION.SDK_INT >= LlamaNativeNpu.MIN_SDK
                        && new File(context.getApplicationInfo().nativeLibraryDir, "libbbllama_npu.so").isFile()
                        && (new File("/vendor/lib64/libcdsprpc.so").exists() || new File("/system/vendor/lib64/libcdsprpc.so").exists());
            default:
                return true;
        }
    }

    /**
     * Loads a GGUF model, replacing the one loaded before. Returns null, or why it failed. The
     * model goes to {@code processor} if that can take it and to the CPU otherwise; see
     * {@link #processor} for what came of it.
     */
    static synchronized byte[] load(byte[] path, int threads, int processor) {
        unload();
        try {
            if (processor == GPU && LlamaNativeGpu.ensureLoaded()) {
                byte[] problem = LlamaNativeGpu.nLoad(path, threads, true);
                if (problem == null) {
                    sProcessor = GPU;
                    return null;
                }
                Log.w(TAG, "Not on the graphics processor: " + new String(problem, StandardCharsets.UTF_8));
            } else if (processor == NPU && LlamaNativeNpu.ensureLoaded()) {
                byte[] problem = LlamaNativeNpu.nLoad(path, threads, true);
                if (problem == null) {
                    sProcessor = NPU;
                    return null;
                }
                Log.w(TAG, "Not on the neural processor: " + new String(problem, StandardCharsets.UTF_8));
            }
        } catch (RuntimeException e) {
            Log.w(TAG, "The processor could not be used", e);
        }
        return nLoad(path, threads, false);
    }

    static synchronized void unload() {
        switch (sProcessor) {
            case GPU:
                LlamaNativeGpu.nUnload();
                break;
            case NPU:
                LlamaNativeNpu.nUnload();
                break;
            default:
                nUnload();
        }
        sProcessor = CPU;
    }

    /** Where the loaded model runs: CPU, GPU or NPU. */
    static int processor() {
        return sProcessor;
    }

    /** The graphics or neural processor the model runs on, as its driver names it; empty for the CPU. */
    static String device() {
        switch (sProcessor) {
            case GPU:
                return new String(LlamaNativeGpu.nDevice(), StandardCharsets.UTF_8);
            case NPU:
                return new String(LlamaNativeNpu.nDevice(), StandardCharsets.UTF_8);
            default:
                return "";
        }
    }

    /** Makes a running {@link #complete} return early. Safe from any thread. */
    static void cancel() {
        switch (sProcessor) {
            case GPU:
                LlamaNativeGpu.nCancel();
                break;
            case NPU:
                LlamaNativeNpu.nCancel();
                break;
            default:
                nCancel();
        }
    }

    /**
     * The most likely words after {@code context} that start with {@code prefix}, best first, one
     * per line as "word TAB score TAB errors". Null if the graphics or neural processor failed:
     * the caller should load the model again without it.
     */
    static byte[] complete(byte[] context, byte[] language, byte[] prefix, int maxEdits, int limit, int budgetMs) {
        switch (sProcessor) {
            case GPU:
                return LlamaNativeGpu.nComplete(context, language, prefix, maxEdits, limit, budgetMs);
            case NPU:
                return LlamaNativeNpu.nComplete(context, language, prefix, maxEdits, limit, budgetMs);
            default:
                return nComplete(context, language, prefix, maxEdits, limit, budgetMs);
        }
    }

    /**
     * Up to {@code count} ways the text may go on after {@code context}, a few words each, one per
     * line; each begins with a word that starts with {@code prefix}. Null if the graphics or
     * neural processor failed.
     */
    static byte[] phrases(byte[] context, byte[] language, byte[] prefix, int count, int maxWords, int budgetMs) {
        switch (sProcessor) {
            case GPU:
                return LlamaNativeGpu.nPhrases(context, language, prefix, count, maxWords, budgetMs);
            case NPU:
                return LlamaNativeNpu.nPhrases(context, language, prefix, count, maxWords, budgetMs);
            default:
                return nPhrases(context, language, prefix, count, maxWords, budgetMs);
        }
    }

    private static native byte[] nLoad(byte[] path, int threads, boolean accelerate);

    private static native byte[] nDevice();

    private static native void nUnload();

    private static native void nCancel();

    private static native byte[] nComplete(byte[] context, byte[] language, byte[] prefix, int maxEdits, int limit, int budgetMs);

    private static native byte[] nPhrases(byte[] context, byte[] language, byte[] prefix, int count, int maxWords, int budgetMs);
}

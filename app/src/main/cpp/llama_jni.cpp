// JNI entry points of com.blackberry.inputmethod.llama.LlamaNative, or of the class named by
// BBLLAMA_JNI_CLASS when this file is built into another variant of the library. Text crosses as
// UTF-8 byte arrays: JNI's own string functions use a modified UTF-8 that cannot carry emoji.
#include <jni.h>

#include <cstdio>
#include <exception>
#include <string>
#include <vector>

#include "llama_engine.h"

namespace {

std::string to_string(JNIEnv *env, jbyteArray bytes) {
    if (!bytes) return std::string();
    const jsize size = env->GetArrayLength(bytes);
    std::string text((size_t) size, '\0');
    if (size > 0) env->GetByteArrayRegion(bytes, 0, size, reinterpret_cast<jbyte *>(&text[0]));
    return text;
}

jbyteArray to_bytes(JNIEnv *env, const std::string &text) {
    jbyteArray bytes = env->NewByteArray((jsize) text.size());
    if (bytes && !text.empty()) env->SetByteArrayRegion(bytes, 0, (jsize) text.size(), reinterpret_cast<const jbyte *>(text.data()));
    return bytes;
}

}  // namespace

#ifndef BBLLAMA_JNI_CLASS
#define BBLLAMA_JNI_CLASS LlamaNative
#endif
#define BBLLAMA_JNI_NAME2(type, name) Java_com_blackberry_inputmethod_llama_##type##_##name
#define BBLLAMA_JNI_NAME(type, name) BBLLAMA_JNI_NAME2(type, name)
#define BBLLAMA_JNI(name) BBLLAMA_JNI_NAME(BBLLAMA_JNI_CLASS, name)

extern "C" {

// Returns null on success, otherwise the reason the model could not be loaded.
JNIEXPORT jbyteArray JNICALL BBLLAMA_JNI(nLoad)(JNIEnv *env, jclass, jbyteArray path, jint threads, jboolean accelerate) {
    std::string error;
    try {
        if (bbllama::load(to_string(env, path), threads, accelerate == JNI_TRUE, error)) return nullptr;
    } catch (const std::exception &e) {
        // A graphics driver reports its failures this way.
        error = e.what();
        try { bbllama::unload(); } catch (...) {}
    }
    return to_bytes(env, error.empty() ? std::string("unknown error") : error);
}

// The graphics or neural processor the model runs on; empty when it runs on the CPU alone.
JNIEXPORT jbyteArray JNICALL BBLLAMA_JNI(nDevice)(JNIEnv *env, jclass) {
    return to_bytes(env, bbllama::device());
}

JNIEXPORT void JNICALL BBLLAMA_JNI(nUnload)(JNIEnv *, jclass) {
    bbllama::unload();
}

JNIEXPORT void JNICALL BBLLAMA_JNI(nCancel)(JNIEnv *, jclass) {
    bbllama::cancel();
}

// One line per word, best first: word, tab, score, tab, typing errors assumed. Null if the
// processor that runs the model failed (a graphics driver error).
JNIEXPORT jbyteArray JNICALL BBLLAMA_JNI(nComplete)(JNIEnv *env, jclass, jbyteArray context, jbyteArray language, jbyteArray prefix,
                                                     jint max_edits, jint limit, jint budget_ms) {
    std::vector<bbllama::Candidate> words;
    try {
        words = bbllama::complete(to_string(env, context), to_string(env, language), to_string(env, prefix), max_edits, limit, budget_ms, nullptr);
    } catch (const std::exception &) {
        return nullptr;
    }
    std::string lines;
    char number[48];
    for (const auto &word : words) {
        snprintf(number, sizeof(number), "\t%.3f\t%d\n", (double) word.score, word.edits);
        lines += word.word;
        lines += number;
    }
    return to_bytes(env, lines);
}

// One phrase per line, see bbllama::phrases(). Null if the processor that runs the model failed.
JNIEXPORT jbyteArray JNICALL BBLLAMA_JNI(nPhrases)(JNIEnv *env, jclass, jbyteArray context, jbyteArray language, jbyteArray prefix,
                                                    jint count, jint max_words, jint budget_ms) {
    std::string lines;
    try {
        for (const std::string &phrase : bbllama::phrases(to_string(env, context), to_string(env, language), to_string(env, prefix), count, max_words, budget_ms)) {
            lines += phrase;
            lines += '\n';
        }
    } catch (const std::exception &) {
        return nullptr;
    }
    return to_bytes(env, lines);
}

}  // extern "C"

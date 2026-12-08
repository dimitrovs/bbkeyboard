// JNI entry points of com.blackberry.inputmethod.llama.LlamaNative. Text crosses as UTF-8 byte
// arrays: JNI's own string functions use a modified UTF-8 that cannot carry emoji.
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

#define BBLLAMA_JNI(name) Java_com_blackberry_inputmethod_llama_LlamaNative_##name

extern "C" {

// Returns null on success, otherwise the reason the model could not be loaded.
JNIEXPORT jbyteArray JNICALL BBLLAMA_JNI(nLoad)(JNIEnv *env, jclass, jbyteArray path, jint threads) {
    std::string error;
    try {
        if (bbllama::load(to_string(env, path), threads, error)) return nullptr;
    } catch (const std::exception &e) {
        error = e.what();
        try { bbllama::unload(); } catch (...) {}
    }
    return to_bytes(env, error.empty() ? std::string("unknown error") : error);
}

JNIEXPORT void JNICALL BBLLAMA_JNI(nUnload)(JNIEnv *, jclass) {
    bbllama::unload();
}

// One line per word, best first: word, tab, score. Null if llama.cpp failed.
JNIEXPORT jbyteArray JNICALL BBLLAMA_JNI(nComplete)(JNIEnv *env, jclass, jbyteArray context, jbyteArray language, jbyteArray prefix,
                                                     jint limit) {
    std::vector<bbllama::Candidate> words;
    try {
        words = bbllama::complete(to_string(env, context), to_string(env, language), to_string(env, prefix), limit, nullptr);
    } catch (const std::exception &) {
        return nullptr;
    }
    std::string lines;
    char number[48];
    for (const auto &word : words) {
        snprintf(number, sizeof(number), "\t%.3f\n", (double) word.score);
        lines += word.word;
        lines += number;
    }
    return to_bytes(env, lines);
}

}  // extern "C"

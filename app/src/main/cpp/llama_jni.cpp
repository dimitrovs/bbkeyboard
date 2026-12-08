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

// One line per word, best first: word, tab, score.
std::string to_lines(const std::vector<bbllama::Candidate> &words) {
    std::string lines;
    char number[48];
    for (const auto &word : words) {
        snprintf(number, sizeof(number), "\t%.3f\n", (double) word.score);
        lines += word.word;
        lines += number;
    }
    return lines;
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
    return to_bytes(env, to_lines(words));
}

// The letter keys: letters[i] is the letter of the key centred at (centres[2i], centres[2i+1]).
JNIEXPORT void JNICALL BBLLAMA_JNI(nSetKeys)(JNIEnv *env, jclass, jintArray letters, jfloatArray centres, jfloat key_width) {
    const jsize n = env->GetArrayLength(letters);
    if (env->GetArrayLength(centres) < 2 * n) return;
    std::vector<jint> codes((size_t) n);
    std::vector<jfloat> points((size_t) n * 2);
    env->GetIntArrayRegion(letters, 0, n, codes.data());
    env->GetFloatArrayRegion(centres, 0, 2 * n, points.data());
    std::vector<bbllama::KeyPosition> keys;
    for (jsize i = 0; i < n; i++) keys.push_back(bbllama::KeyPosition{(char32_t) codes[(size_t) i], points[(size_t) i * 2], points[(size_t) i * 2 + 1]});
    bbllama::set_keys(keys, key_width);
}

// The words a swipe means, in the same form as nComplete. Points as x0, y0, x1, y1, ...
JNIEXPORT jboolean JNICALL BBLLAMA_JNI(nLoadSwipeModel)(JNIEnv *env, jclass, jbyteArray data) {
    const jsize n = env->GetArrayLength(data);
    std::vector<uint8_t> bytes((size_t) n);
    env->GetByteArrayRegion(data, 0, n, reinterpret_cast<jbyte *>(bytes.data()));
    try {
        return bbllama::load_swipe_model(bytes) ? JNI_TRUE : JNI_FALSE;
    } catch (const std::exception &) {
        return JNI_FALSE;
    }
}

JNIEXPORT jbyteArray JNICALL BBLLAMA_JNI(nSwipe)(JNIEnv *env, jclass, jbyteArray context, jbyteArray language, jfloatArray points, jboolean finished,
                                                  jint limit) {
    const jsize n = env->GetArrayLength(points) / 3;
    std::vector<jfloat> flat((size_t) n * 3);
    env->GetFloatArrayRegion(points, 0, n * 3, flat.data());
    std::vector<float> xs((size_t) n), ys((size_t) n), ts((size_t) n);
    for (jsize i = 0; i < n; i++) {
        xs[(size_t) i] = flat[(size_t) i * 3];
        ys[(size_t) i] = flat[(size_t) i * 3 + 1];
        ts[(size_t) i] = flat[(size_t) i * 3 + 2];
    }
    std::vector<bbllama::Candidate> words;
    try {
        words = bbllama::swipe(to_string(env, context), to_string(env, language), xs, ys, ts, finished, limit, nullptr);
    } catch (const std::exception &) {
        return nullptr;
    }
    return to_bytes(env, to_lines(words));
}

}  // extern "C"

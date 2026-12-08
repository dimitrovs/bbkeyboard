// Word prediction with a language model run by llama.cpp. Not part of the original app.
//
// The model is never asked to "chat". It is given the text before the cursor as plain text to
// continue, and it is run once per word: that one run gives, for every token of its vocabulary,
// how likely it is to come next. The tokens that are words beginning with the letters typed so
// far are the suggestions; each further letter only filters the same answer again, without
// running the model. Words that take more than one token cannot be offered this way, and a token
// is offered whether or not it is a whole word: the price of one run.
//
// The plain-text prompt and the snapshots of the model state (so that the text before the cursor
// is evaluated only once) follow the Lokey keyboard, https://github.com/Ninnix/lokey, Copyright (c)
// 2026 Nicolo' D'Evangelista, MIT License; see THIRD_PARTY_NOTICES.md.

#include "llama_engine.h"

#include <algorithm>
#include <chrono>
#include <cmath>
#include <cstdint>
#include <mutex>

#include "llama.h"

#ifdef __ANDROID__
#include <android/log.h>
#endif

namespace bbllama {
namespace {

constexpr int kContextSize = 256;      // tokens the model can hold
constexpr int kMaxPromptTokens = 224;
constexpr int kMaxKey = 32;            // longest word, in letters
constexpr int kCheckpoints = 2;        // prompts whose model state is kept (about 20 MB each): this word's and the last
constexpr float kScoreWindow = 6.0f;   // candidates this much below the best one are dropped
// The keyboard shows words on the key of their next letter, one word per key. Besides the `limit`
// likeliest words, up to kExtraWords more are offered, down to kWideWindow below the best one,
// if they go on with a letter that no word offered so far goes on with.
constexpr float kWideWindow = 10.0f;
constexpr int kExtraWords = 4;
// Swiping. A word is considered only if the swipe starts and ends within kSwipeReach key widths of
// its first and last key. Its score is the model's (natural log of its probability) minus
// kSwipeShape times the mean square distance, in key widths, between the swipe and the line
// through the word's keys. Both were tuned on simulated swipes of 30 sentences (2026-12-07): about
// 96% of words right in everyday sentences, 73% in sentences with unexpected words, which a
// larger kSwipeShape helps and everyday words suffer from.
constexpr float kSwipeReach = 1.5f;
constexpr float kSwipeShape = 5.0f;

enum : uint8_t {
    kWord = 1,        // can start or continue a word
    kSpace = 2,       // begins with a space: starts a new word
    kTail = 4,        // the word ends inside this token ("ing," or "s ")
    kEnds = 8,        // a word before this token is complete (it begins with a space, punctuation...)
    kApostrophe = 16  // begins with an apostrophe: cannot start a word
};

struct Token {
    uint32_t text = 0;  // offset into g_text: the letters of the token, UTF-8
    uint32_t key = 0;   // offset into g_keys: the same, folded for comparison
    uint16_t text_len = 0;
    uint8_t key_len = 0;
    uint8_t flags = 0;
};

struct Checkpoint {
    std::vector<llama_token> tokens;  // the prompt
    std::vector<uint8_t> state;       // model memory after reading it
    std::vector<float> log_probs;     // what the model expects next
    uint64_t used = 0;
};

std::mutex g_mutex;

llama_model *g_model = nullptr;
llama_context *g_ctx = nullptr;
llama_batch_ext *g_batch = nullptr;
const llama_vocab *g_vocab = nullptr;
int g_vocab_size = 0;
std::vector<Token> g_tokens;
std::vector<char> g_text;
std::vector<char32_t> g_keys;
Checkpoint g_checkpoints[kCheckpoints];
int g_current = -1;  // the checkpoint the model memory currently equals, or -1
uint64_t g_clock = 0;
bool g_backend_ready = false;

double now_ms() {
    return std::chrono::duration<double, std::milli>(std::chrono::steady_clock::now().time_since_epoch()).count();
}

void log_callback(enum ggml_log_level level, const char *text, void *) {
    if (level != GGML_LOG_LEVEL_ERROR && level != GGML_LOG_LEVEL_WARN) return;
#ifdef __ANDROID__
    __android_log_print(level == GGML_LOG_LEVEL_ERROR ? ANDROID_LOG_ERROR : ANDROID_LOG_WARN, "bbllama", "%s", text);
#else
    fputs(text, stderr);
#endif
}

bool decode_utf8(const std::string &s, std::u32string &out) {
    out.clear();
    size_t i = 0;
    const size_t n = s.size();
    while (i < n) {
        const unsigned char c = (unsigned char) s[i];
        char32_t cp;
        size_t extra;
        if (c < 0x80) { cp = c; extra = 0; }
        else if (c >= 0xC2 && c <= 0xDF) { cp = c & 0x1F; extra = 1; }
        else if (c >= 0xE0 && c <= 0xEF) { cp = c & 0x0F; extra = 2; }
        else if (c >= 0xF0 && c <= 0xF4) { cp = c & 0x07; extra = 3; }
        else return false;
        if (i + extra >= n) return false;
        for (size_t k = 1; k <= extra; k++) {
            const unsigned char d = (unsigned char) s[i + k];
            if ((d & 0xC0) != 0x80) return false;
            cp = (cp << 6) | (d & 0x3F);
        }
        if ((extra == 2 && cp < 0x800) || (extra == 3 && cp < 0x10000) || cp > 0x10FFFF || (cp >= 0xD800 && cp <= 0xDFFF)) return false;
        out.push_back(cp);
        i += extra + 1;
    }
    return true;
}

void append_utf8(std::string &out, char32_t c) {
    if (c < 0x80) {
        out.push_back((char) c);
    } else if (c < 0x800) {
        out.push_back((char) (0xC0 | (c >> 6)));
        out.push_back((char) (0x80 | (c & 0x3F)));
    } else if (c < 0x10000) {
        out.push_back((char) (0xE0 | (c >> 12)));
        out.push_back((char) (0x80 | ((c >> 6) & 0x3F)));
        out.push_back((char) (0x80 | (c & 0x3F)));
    } else {
        out.push_back((char) (0xF0 | (c >> 18)));
        out.push_back((char) (0x80 | ((c >> 12) & 0x3F)));
        out.push_back((char) (0x80 | ((c >> 6) & 0x3F)));
        out.push_back((char) (0x80 | (c & 0x3F)));
    }
}

bool is_apostrophe(char32_t c) {
    return c == '\'' || c == 0x2019;
}

// Whether a character is part of a word, for scripts that separate words with spaces. Not a
// complete table of Unicode letters: digits, punctuation and symbols of the common blocks are
// excluded and the rest of the alphabetic blocks is taken as letters.
bool is_letter(char32_t c) {
    if (c < 0x80) return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z');
    if (c < 0xC0) return c == 0xAA || c == 0xB5 || c == 0xBA;
    if (c < 0x250) return c != 0xD7 && c != 0xF7;
    if (c < 0x370) return true;                                     // IPA, modifiers, combining marks
    if (c < 0x400) return c != 0x37E && c != 0x387;                 // Greek
    if (c < 0x530) return c != 0x482;                               // Cyrillic
    if (c < 0x590) return (c >= 0x531 && c <= 0x556) || (c >= 0x561 && c <= 0x587);  // Armenian
    if (c < 0x600) return (c >= 0x591 && c <= 0x5C7 && c != 0x5BE && c != 0x5C0 && c != 0x5C3 && c != 0x5C6) || (c >= 0x5D0 && c <= 0x5F2);  // Hebrew
    if (c < 0x700) return (c >= 0x610 && c <= 0x61A) || (c >= 0x620 && c <= 0x65F) || (c >= 0x66E && c <= 0x6D3) || (c >= 0x6D5 && c <= 0x6EF) || (c >= 0x6FA && c <= 0x6FF);  // Arabic
    if (c < 0x900) return c >= 0x750 && (c <= 0x77F || c >= 0x8A0);
    if (c < 0xE00) return !((c & 0x7F) >= 0x64 && (c & 0x7F) <= 0x6F);  // Indic scripts: not danda and digits
    if (c < 0x1100) return (c >= 0xE01 && c <= 0xE4E && c != 0xE3F) || (c >= 0xE81 && c <= 0xECD) || (c >= 0x10A0 && c <= 0x10FF && c != 0x10FB);
    if (c < 0x1200) return true;                                    // Hangul jamo
    if (c < 0x1E00) return false;
    if (c < 0x2000) return true;                                    // Latin additional, Greek extended
    if (c == 0x200C || c == 0x200D) return true;                    // joiners
    if (c < 0x3040) return false;
    if (c < 0x3100) return c != 0x30A0 && c != 0x30FB && c != 0x3097 && c != 0x3098;  // kana
    if (c >= 0x3131 && c <= 0x318E) return true;                    // Hangul compatibility jamo
    if ((c >= 0x3400 && c <= 0x4DBF) || (c >= 0x4E00 && c <= 0x9FFF)) return true;    // CJK
    if (c >= 0xAC00 && c <= 0xD7A3) return true;                    // Hangul
    if (c >= 0xF900 && c <= 0xFAFF) return true;
    if ((c >= 0xFF21 && c <= 0xFF3A) || (c >= 0xFF41 && c <= 0xFF5A) || (c >= 0xFF66 && c <= 0xFFDC)) return true;
    if (c >= 0x20000 && c <= 0x2FA1F) return true;
    return false;
}

// Lower case, and for Latin letters without their accent, so that "cafe" finds "café".
char32_t fold(char32_t c) {
    if (c < 0x80) return (c >= 'A' && c <= 'Z') ? c + 32 : c;
    if (c < 0xC0) return c;
    if (c < 0x100) {
        static const char kLatin1[] = "aaaaaa?ceeeeiiii?nooooo?ouuuuy??aaaaaa?ceeeeiiii?nooooo?ouuuuy?y";
        const char base = kLatin1[c - 0xC0];
        if (base != '?') return (char32_t) base;
        return (c < 0xDF && c != 0xD7) ? c + 0x20 : c;  // Æ Ð Þ to lower case; ß æ ð þ unchanged
    }
    if (c < 0x180) {
        static const char kLatinA[] =
                "aaaaaaccccccccddddeeeeeeeeeegggggggghhhhiiiiiiiiii??jjkkkllllllllllnnnnnnnnnoooooo??rrrrrrsssssssstttttt"
                "uuuuuuuuuuuuwwyyyzzzzzzs";
        const char base = kLatinA[c - 0x100];
        if (base != '?') return (char32_t) base;
        return c | 1;  // Ĳ Œ to lower case
    }
    if (c < 0x250) {
        if (c == 0x178) return 'y';
        return ((c >= 0x1F8 && c <= 0x21F) && !(c & 1)) ? c + 1 : c;
    }
    if (c >= 0x386 && c <= 0x3AB) {  // Greek
        if (c == 0x386) return 0x3AC;
        if (c >= 0x388 && c <= 0x38A) return c + 0x25;
        if (c == 0x38C) return 0x3CC;
        if (c == 0x38E || c == 0x38F) return c + 0x3F;
        if (c >= 0x391 && c != 0x3A2) return c + 0x20;
        return c;
    }
    if (c == 0x3C2) return 0x3C3;
    if (c >= 0x400 && c <= 0x40F) return c + 0x50;  // Cyrillic
    if (c >= 0x410 && c <= 0x42F) return c + 0x20;
    if (c >= 0x460 && c <= 0x52F) {
        if (c >= 0x482 && c <= 0x489) return c;
        if (c == 0x4C0) return 0x4CF;
        if (c >= 0x4C1 && c <= 0x4CE) return (c & 1) ? c + 1 : c;
        return (c & 1) ? c : c + 1;
    }
    if (c >= 0x531 && c <= 0x556) return c + 0x30;  // Armenian
    if (c >= 0x1E00 && c <= 0x1EFF) {
        if (c >= 0x1E96 && c <= 0x1E9F) return c == 0x1E9E ? 0xDF : c;
        return (c & 1) ? c : c + 1;
    }
    return c;
}

std::string token_piece(llama_token id) {
    char buffer[256];
    const int n = llama_token_to_piece(g_vocab, id, buffer, sizeof(buffer), 0, false);
    return n > 0 ? std::string(buffer, (size_t) n) : std::string();
}

void build_token_table() {
    g_tokens.assign((size_t) g_vocab_size, Token());
    g_text.clear();
    g_keys.clear();
    std::u32string cps;
    std::string text;
    for (llama_token id = 0; id < g_vocab_size; id++) {
        Token &token = g_tokens[(size_t) id];
        if (llama_vocab_is_eog(g_vocab, id)) {
            token.flags = kEnds;
            continue;
        }
        if (llama_vocab_is_control(g_vocab, id)) continue;
        const std::string piece = token_piece(id);
        if (piece.empty()) continue;
        if (!decode_utf8(piece, cps)) {
            // Part of a character split over several tokens. Not followed, which loses a few rare words.
            const unsigned char first = (unsigned char) piece[0];
            if (first < 0x80 && !is_letter(first) && !is_apostrophe(first)) token.flags = kEnds;
            continue;
        }
        const bool space = cps.size() > 1 && cps[0] == ' ' && is_letter(cps[1]);
        size_t begin = space ? 1 : 0;
        if (!is_letter(cps[begin]) && !is_apostrophe(cps[begin])) {
            token.flags = kEnds;
            continue;
        }
        size_t end = begin;
        while (end < cps.size() && (is_letter(cps[end]) || is_apostrophe(cps[end]))) end++;
        const bool tail = end < cps.size();
        if (tail) {
            while (end > begin && is_apostrophe(cps[end - 1])) end--;
            if (end == begin) {  // a closing quote
                token.flags = kEnds;
                continue;
            }
        }
        text.clear();
        const size_t key_start = g_keys.size();
        for (size_t i = begin; i < end; i++) {
            append_utf8(text, cps[i]);
            if (!is_apostrophe(cps[i])) g_keys.push_back(fold(cps[i]));
        }
        const size_t key_len = g_keys.size() - key_start;
        if (key_len > kMaxKey || text.size() > 0xFFFF) {
            g_keys.resize(key_start);
            continue;
        }
        token.text = (uint32_t) g_text.size();
        token.text_len = (uint16_t) text.size();
        g_text.insert(g_text.end(), text.begin(), text.end());
        token.key = (uint32_t) key_start;
        token.key_len = (uint8_t) key_len;
        token.flags = kWord | (space ? (kSpace | kEnds) : 0) | (tail ? kTail : 0) | (is_apostrophe(cps[begin]) ? kApostrophe : 0);
    }
}

float log_sum_exp(const float *logits) {
    float high = -INFINITY;
    for (int i = 0; i < g_vocab_size; i++) if (logits[i] > high) high = logits[i];
    if (!std::isfinite(high)) return INFINITY;
    double sum = 0;
    for (int i = 0; i < g_vocab_size; i++) sum += std::exp((double) (logits[i] - high));
    return high + (float) std::log(sum);
}

// Gives the model `count` more tokens after the `position` it has read; returns what it expects next.
const float *feed(const llama_token *tokens, int count, int position) {
    llama_batch_ext_clear(g_batch);
    for (int i = 0; i < count; i++) {
        const int32_t index = llama_batch_ext_add_token(g_batch, 0, tokens[i]);
        if (index < 0) return nullptr;
        const llama_pos pos = position + i;
        if (!llama_batch_ext_set_pos(g_batch, index, &pos)) return nullptr;
        if (i == count - 1 && !llama_batch_ext_set_output_logits(g_batch, index, true)) return nullptr;
    }
    if (llama_process(g_ctx, LLAMA_PROCESS_TYPE_DECODE, g_batch) != 0) return nullptr;
    return llama_get_logits_ith(g_ctx, -1);
}

void forget() {
    llama_memory_clear(llama_get_memory(g_ctx), true);
    g_current = -1;
}

bool restore(int checkpoint) {
    const Checkpoint &saved = g_checkpoints[checkpoint];
    if (llama_state_set_data(g_ctx, saved.state.data(), saved.state.size()) == saved.state.size()) {
        g_current = checkpoint;
        return true;
    }
    forget();
    return false;
}

// Makes the model read the prompt, reusing the longest snapshot that is a beginning of it.
// Afterwards g_current is the checkpoint for exactly this prompt.
bool read_prompt(const std::vector<llama_token> &tokens, Stats *stats) {
    const int n = (int) tokens.size();
    int best = -1;
    int reused = 0;
    for (int i = 0; i < kCheckpoints; i++) {
        const Checkpoint &saved = g_checkpoints[i];
        const int count = (int) saved.tokens.size();
        if (count > reused && count <= n && std::equal(saved.tokens.begin(), saved.tokens.end(), tokens.begin())) {
            best = i;
            reused = count;
        }
    }
    if (best >= 0 && reused == n) {
        g_checkpoints[best].used = ++g_clock;
        return g_current == best || restore(best);
    }
    // The model mixes attention with recurrent layers, whose memory cannot be rolled back to an
    // arbitrary token: either continue from a whole snapshot or start again.
    if (best < 0 || (g_current != best && !restore(best))) {
        forget();
        reused = 0;
    }
    g_current = -1;
    const float *logits = feed(tokens.data() + reused, n - reused, reused);
    if (!logits) {
        forget();
        return false;
    }
    if (stats) stats->decoded_tokens = n - reused;
    int slot = 0;
    for (int i = 1; i < kCheckpoints; i++) if (g_checkpoints[i].used < g_checkpoints[slot].used) slot = i;
    Checkpoint &saved = g_checkpoints[slot];
    saved.tokens = tokens;
    const float normalizer = log_sum_exp(logits);
    saved.log_probs.resize((size_t) g_vocab_size);
    for (int i = 0; i < g_vocab_size; i++) saved.log_probs[(size_t) i] = logits[i] - normalizer;
    saved.state.resize(llama_state_get_size(g_ctx));
    if (llama_state_get_data(g_ctx, saved.state.data(), saved.state.size()) != saved.state.size()) {
        saved = Checkpoint();
        forget();
        return false;
    }
    saved.used = ++g_clock;
    g_current = slot;
    return true;
}

void close_model() {
    if (g_batch) llama_batch_ext_free(g_batch);
    if (g_ctx) llama_free(g_ctx);
    if (g_model) llama_model_free(g_model);
    g_batch = nullptr;
    g_ctx = nullptr;
    g_model = nullptr;
    g_vocab = nullptr;
    g_vocab_size = 0;
    g_current = -1;
    for (Checkpoint &saved : g_checkpoints) saved = Checkpoint();
    std::vector<Token>().swap(g_tokens);
    std::vector<char>().swap(g_text);
    std::vector<char32_t>().swap(g_keys);
}

// The one run of the model for the text before the word: "English text:\n" followed by that
// text. A word token carries its leading space, so trailing spaces are left out of the prompt and
// asked of the first token instead (`root_space`). Returns what the model expects next, or null.
// Nothing is run if the same text was read before (the same word, a letter more). Call with
// g_mutex held.
const std::vector<float> *read_text(const std::string &context, const std::string &language, bool &root_space, Stats *stats) {
    if (!g_ctx) return nullptr;
    const double started = now_ms();
    std::string prompt = language + " text:\n" + context;
    size_t end = prompt.size();
    while (end > 0 && (prompt[end - 1] == ' ' || prompt[end - 1] == '\t')) end--;
    root_space = end < prompt.size();
    prompt.resize(end);
    std::vector<llama_token> tokens((size_t) kMaxPromptTokens);
    const int n = llama_tokenize(g_vocab, prompt.data(), (int32_t) prompt.size(), tokens.data(), kMaxPromptTokens, true, false);
    if (n <= 0) return nullptr;  // empty, or longer than the model is given room for
    tokens.resize((size_t) n);
    if (stats) stats->context_tokens = n;
    if (!read_prompt(tokens, stats)) return nullptr;
    if (stats) stats->context_ms = now_ms() - started;
    return &g_checkpoints[g_current].log_probs;
}

// Whether a token can be offered as a word at the start of the text to come.
bool starts_word(const Token &token, bool root_space) {
    return (token.flags & kWord) && !(token.flags & kApostrophe) && ((token.flags & kSpace) != 0) == root_space;
}

// ---- swiping ----

struct KeyCenter {
    char32_t letter;  // folded, as in g_keys
    float x, y;
};
std::vector<KeyCenter> g_layout;
float g_key_width = 0;

constexpr int kSwipePoints = 32;  // both paths are compared at this many evenly spaced points

// `count` points evenly spaced along the line through `xs`, `ys` (n points), into out_x, out_y.
void resample(const float *xs, const float *ys, int n, float *out_x, float *out_y) {
    float length = 0;
    for (int i = 1; i < n; i++) length += std::hypot(xs[i] - xs[i - 1], ys[i] - ys[i - 1]);
    if (n == 1 || length <= 0) {
        for (int k = 0; k < kSwipePoints; k++) { out_x[k] = xs[0]; out_y[k] = ys[0]; }
        return;
    }
    const float step = length / (kSwipePoints - 1);
    int segment = 1;
    float before = 0;  // length of the line up to the start of `segment`
    for (int k = 0; k < kSwipePoints; k++) {
        const float at = std::min(step * (float) k, length);
        while (segment < n - 1 && before + std::hypot(xs[segment] - xs[segment - 1], ys[segment] - ys[segment - 1]) < at) {
            before += std::hypot(xs[segment] - xs[segment - 1], ys[segment] - ys[segment - 1]);
            segment++;
        }
        const float piece = std::hypot(xs[segment] - xs[segment - 1], ys[segment] - ys[segment - 1]);
        const float t = piece > 0 ? std::min(1.0f, (at - before) / piece) : 0;
        out_x[k] = xs[segment - 1] + t * (xs[segment] - xs[segment - 1]);
        out_y[k] = ys[segment - 1] + t * (ys[segment] - ys[segment - 1]);
    }
}

const KeyCenter *key_of(char32_t letter) {
    for (const KeyCenter &key : g_layout) if (key.letter == letter) return &key;
    return nullptr;
}

}  // namespace

bool load(const std::string &path, int threads, std::string &error) {
    std::lock_guard<std::mutex> lock(g_mutex);
    close_model();
    if (!g_backend_ready) {
        llama_log_set(log_callback, nullptr);
        llama_backend_init();
        g_backend_ready = true;
    }
    llama_model_params model_params = llama_model_default_params();
    model_params.n_gpu_layers = 0;  // the CPU only
    g_model = llama_model_load_from_file(path.c_str(), model_params);
    if (!g_model) {
        error = "the file could not be loaded as a GGUF model";
        return false;
    }
    if (llama_model_has_encoder(g_model) || !llama_model_has_decoder(g_model)) {
        error = "not a text generation model";
        close_model();
        return false;
    }
    llama_context_params context_params = llama_context_default_params();
    context_params.n_ctx = kContextSize;
    context_params.n_batch = kContextSize;
    context_params.n_ubatch = kContextSize / 2;
    context_params.n_seq_max = 1;
    context_params.n_threads = threads;
    context_params.n_threads_batch = threads;
    context_params.no_perf = true;
    g_ctx = llama_init_from_model(g_model, context_params);
    if (!g_ctx) {
        error = "not enough memory to run the model";
        close_model();
        return false;
    }
    g_batch = llama_batch_ext_init(g_ctx);
    g_vocab = llama_model_get_vocab(g_model);
    g_vocab_size = llama_vocab_n_tokens(g_vocab);
    if (!g_batch || g_vocab_size <= 0) {
        error = "the model has no vocabulary";
        close_model();
        return false;
    }
    build_token_table();
    return true;
}

void unload() {
    std::lock_guard<std::mutex> lock(g_mutex);
    close_model();
}

bool is_loaded() {
    std::lock_guard<std::mutex> lock(g_mutex);
    return g_ctx != nullptr;
}

std::vector<Candidate> complete(const std::string &context, const std::string &language,
                                const std::string &prefix, int limit, Stats *stats) {
    std::vector<Candidate> result;
    std::lock_guard<std::mutex> lock(g_mutex);
    bool root_space = false;
    const std::vector<float> *answer = read_text(context, language, root_space, stats);
    if (!answer) return result;
    const std::vector<float> &scores = *answer;
    const double filtering = now_ms();

    std::u32string typed_chars;
    if (!decode_utf8(prefix, typed_chars)) return result;
    std::u32string typed;
    for (char32_t c : typed_chars) {
        if (is_apostrophe(c)) continue;
        if (typed.size() == kMaxKey) return result;
        typed.push_back(fold(c));
    }

    // Every token that begins a word with the typed letters. A token exactly as long as the typed
    // letters is left out: it is the typed word itself, which the caller lists anyway, or a piece
    // of a longer word ("sto"). So are single capital letters other than "I" and "A", which are
    // pieces of longer words too ("S", "D").
    std::vector<llama_token> matches;
    float best = -INFINITY;
    for (llama_token id = 0; id < g_vocab_size; id++) {
        const Token &token = g_tokens[(size_t) id];
        if (!starts_word(token, root_space) || token.key_len <= typed.size()) continue;
        if (token.key_len == 1 && token.text_len == 1) {
            const char c = g_text[token.text];
            if (c >= 'A' && c <= 'Z' && c != 'I' && c != 'A') continue;
        }
        if (!std::equal(typed.begin(), typed.end(), g_keys.data() + token.key)) continue;
        const float score = scores[(size_t) id];
        if (score < best - kWideWindow) continue;
        matches.push_back(id);
        best = std::max(best, score);
    }
    std::sort(matches.begin(), matches.end(), [&](llama_token a, llama_token b) { return scores[(size_t) a] > scores[(size_t) b]; });

    // The likeliest words, then words for keys that have none yet (see kExtraWords). Of two tokens
    // that are the same word ("Store", "store") the likelier one is kept.
    std::vector<std::u32string> keys;
    std::vector<char32_t> letters;
    int likely = 0, extras = 0;
    for (llama_token id : matches) {
        const float below = best - scores[(size_t) id];
        if (below > kWideWindow || (likely >= limit && extras >= kExtraWords)) break;
        const Token &token = g_tokens[(size_t) id];
        std::u32string key(g_keys.data() + token.key, token.key_len);
        if (std::find(keys.begin(), keys.end(), key) != keys.end()) continue;
        keys.push_back(key);
        const char32_t letter = key[typed.size()];
        const bool new_key = std::find(letters.begin(), letters.end(), letter) == letters.end();
        if (below <= kScoreWindow && likely < limit) {
            likely++;
        } else if (extras < kExtraWords && new_key) {
            extras++;
        } else {
            continue;
        }
        letters.push_back(letter);
        result.push_back(Candidate{std::string(g_text.data() + token.text, token.text_len), scores[(size_t) id]});
    }
    if (stats) stats->filter_ms = now_ms() - filtering;
    return result;
}

void set_keys(const std::vector<KeyPosition> &keys, float key_width) {
    std::lock_guard<std::mutex> lock(g_mutex);
    g_layout.clear();
    for (const KeyPosition &key : keys) {
        const char32_t letter = fold(key.letter);
        if (is_letter(letter) && !key_of(letter)) g_layout.push_back(KeyCenter{letter, key.x, key.y});
    }
    g_key_width = key_width;
}

std::vector<Candidate> swipe(const std::string &context, const std::string &language, const std::vector<float> &xs,
                             const std::vector<float> &ys, int limit, Stats *stats) {
    std::vector<Candidate> result;
    std::lock_guard<std::mutex> lock(g_mutex);
    const int n = (int) std::min(xs.size(), ys.size());
    if (n < 2 || g_layout.empty() || g_key_width <= 0) return result;
    bool root_space = false;
    const std::vector<float> *answer = read_text(context, language, root_space, stats);
    if (!answer) return result;
    const std::vector<float> &scores = *answer;
    const double matching = now_ms();

    float swipe_x[kSwipePoints], swipe_y[kSwipePoints];
    resample(xs.data(), ys.data(), n, swipe_x, swipe_y);
    const float start_x = xs[0], start_y = ys[0], end_x = xs[(size_t) n - 1], end_y = ys[(size_t) n - 1];
    const float reach = kSwipeReach * g_key_width;

    struct Match {
        llama_token id;
        float score;
    };
    std::vector<Match> matches;
    float path_x[kMaxKey], path_y[kMaxKey], word_x[kSwipePoints], word_y[kSwipePoints];
    for (llama_token id = 0; id < g_vocab_size; id++) {
        const Token &token = g_tokens[(size_t) id];
        if (!starts_word(token, root_space) || token.key_len < 2) continue;
        const char32_t *letters = g_keys.data() + token.key;
        // Quick test first: the swipe starts near the word's first key and ends near its last.
        const KeyCenter *first = key_of(letters[0]);
        const KeyCenter *last = key_of(letters[token.key_len - 1]);
        if (!first || !last || std::hypot(first->x - start_x, first->y - start_y) > reach || std::hypot(last->x - end_x, last->y - end_y) > reach) continue;
        // The line the word draws: through the centres of its keys, a doubled letter once.
        int points = 0;
        bool on_keyboard = true;
        for (int i = 0; i < token.key_len && on_keyboard; i++) {
            const KeyCenter *key = key_of(letters[i]);
            if (!key) { on_keyboard = false; break; }
            if (points > 0 && path_x[points - 1] == key->x && path_y[points - 1] == key->y) continue;
            path_x[points] = key->x;
            path_y[points] = key->y;
            points++;
        }
        if (!on_keyboard) continue;
        resample(path_x, path_y, points, word_x, word_y);
        // How far the swipe strays from that line, in key widths (mean square over the points).
        float spread = 0;
        for (int k = 0; k < kSwipePoints; k++) {
            const float dx = (swipe_x[k] - word_x[k]) / g_key_width, dy = (swipe_y[k] - word_y[k]) / g_key_width;
            spread += dx * dx + dy * dy;
        }
        spread /= kSwipePoints;
        matches.push_back(Match{id, scores[(size_t) id] - kSwipeShape * spread});
    }
    std::sort(matches.begin(), matches.end(), [](const Match &a, const Match &b) { return a.score > b.score; });
    std::vector<std::u32string> keys;
    for (const Match &match : matches) {
        if ((int) result.size() >= limit) break;
        const Token &token = g_tokens[(size_t) match.id];
        std::u32string key(g_keys.data() + token.key, token.key_len);
        if (std::find(keys.begin(), keys.end(), key) != keys.end()) continue;  // "The" and "the"
        keys.push_back(key);
        result.push_back(Candidate{std::string(g_text.data() + token.text, token.text_len), match.score});
    }
    if (stats) stats->filter_ms = now_ms() - matching;
    return result;
}

}  // namespace bbllama

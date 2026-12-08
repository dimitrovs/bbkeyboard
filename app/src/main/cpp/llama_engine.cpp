// Word prediction with a language model run by llama.cpp. Not part of the original app.
//
// The model is never asked to "chat". It is given the text before the cursor as plain text to
// continue, and it is run once per word: that one run gives, for every token of its vocabulary,
// how likely it is to come next. The tokens that are words beginning with the letters typed so
// far are the suggestions; each further letter only filters the same answer again, without
// running the model. A token is offered whether or not it is a whole word: the price of one run.
//
// Words of more than one token take at most one step more. Typing: once the typed letters are
// more than one token ("giraf" is "gir" + "af"), the first tokens are added to the prompt and
// read once (add_longer). Swiping: when no word of one token fits the swipe well, the best first
// tokens of longer words are tried together in one batch (branch).
//
// Swipes are read by a small network (OpenSwipe's, swipe_net.h, trained on real swipes) that gives,
// along the swipe, how likely the finger is on each key. A token's fit is how likely the swipe
// spells its keys; there is no word list: the model's tokens are the words. Without the network,
// a token's fit is how closely the swipe follows the line through its keys. On 491 real swipes of
// FUTO's test set (2026-12-08), the first guess was right for 92.9% with the network, 88.0% without.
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
#include "swipe_net.h"

#ifdef __ANDROID__
#include <android/log.h>
#endif

namespace bbllama {
namespace {

constexpr int kContextSize = 256;      // tokens the model can hold
constexpr int kMaxPromptTokens = 224;
constexpr int kMaxKey = 32;            // longest word, in letters
constexpr int kCheckpoints = 3;        // prompts whose model state is kept (about 20 MB each): this word's, the last, and one with the start of a long typed word
// A swipe that no word of one token fits well also tries, in one batch, the kBranches best first
// tokens of longer words, to find words of two tokens ("gir" + "affe"). 4 branches did almost as
// well; 8 no better. About 8 ms each on an Apple M3.
constexpr int kBranches = 6;
constexpr float kScoreWindow = 6.0f;   // candidates this much below the best one are dropped
// The keyboard shows words on the key of their next letter, one word per key. Besides the `limit`
// likeliest words, up to kExtraWords more are offered, down to kWideWindow below the best one,
// if they go on with a letter that no word offered so far goes on with.
constexpr float kWideWindow = 10.0f;
constexpr int kExtraWords = 4;
// Words of more than one token for long typed words are dropped below this score: what follows
// a token that is not how the model begins the word is mostly nonsense ("gira" + "ar").
constexpr float kLongerFloor = -15.0f;
// Swiping. A word is considered only if the swipe starts and ends within kSwipeReach key widths of
// its first and last key. Its score is the model's (natural log of its probability) minus
// kSwipeShape times the mean square distance, in key widths, between the swipe and the line
// through the word's keys. Tuned on simulated swipes (2026-12-07, host_test.cpp): with the second
// step below, 99% of words right in everyday sentences, 87% in sentences of unexpected words and
// 84% in sentences with words of two tokens (giraffe, toothbrush); without it 99%, 79% and 73%.
constexpr float kSwipeReach = 1.5f;
constexpr float kSwipeShape = 5.0f;
// The first token of a two-token word must pass its keys within kSwipeFollow key widths.
constexpr float kSwipeFollow = 1.2f;
// Second tokens less likely than this (natural log) after their first are not tried.
constexpr float kSecondFloor = -12.0f;
// First tokens are tried in order of the model's score, plus kStemCover times the share of the
// swipe they account for, minus their shape mismatch: a piece that covers half of the swipe
// ("gir" of "giraffe") is not beaten by a short common word ("guy") for being less common.
constexpr float kStemCover = 8.0f;
// The second step is run only if even the best word of one token fits the swipe worse than this
// (mean square distance, in key widths): a clean match needs no longer word.
constexpr float kSwipeGate = 0.4f;
// With the swipe network (load_swipe_model), a word's fit is how likely the network finds that the
// swipe spells it (CTC, natural log). Words are scored model + kNetWeight x fit. The second step runs
// when the best first token of a longer word scores more than kNetGate above the best whole word.
float kNetWeight = 1.0f;
float kNetGate = 6.0f;
// Tokens whose keys the swipe begins with less likely than this (natural log) are not looked at.
float kNetFloor = -20.0f;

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
// For the branches of swipe(): a second context on the same model with a sequence per branch,
// made the first time it is needed. Each sequence holds its own copy of the model's recurrent
// state (about 20 MB), which is why the main context has only one.
llama_context *g_branch_ctx = nullptr;
llama_batch_ext *g_branch_batch = nullptr;
std::vector<uint8_t> g_sequence;  // the text's state, carried from the main context to that one
const llama_vocab *g_vocab = nullptr;
int g_vocab_size = 0;
std::vector<Token> g_tokens;
std::vector<char> g_text;
std::vector<char32_t> g_keys;
Checkpoint g_checkpoints[kCheckpoints];
std::vector<float> g_branch_probs;  // kBranches rows of g_vocab_size: what follows each branch token
std::vector<float> g_branch_ends;   // for each branch token, the natural log of how likely the word ends there
int g_branch_count = kBranches;     // how many branches swipe() tries (BBBRANCHES in the host test)
int g_current = -1;  // the checkpoint the model memory currently equals, or -1
bbswipe::SwipeNet g_net;  // empty: swipes are matched by shape alone
// The tokens that can start a word, by their keys (see spelled()).
struct Spelled {
    uint32_t keys;   // offset into SpelledList::keys
    uint8_t length;
    llama_token id;
};
struct SpelledList {
    std::vector<uint8_t> keys;  // index into g_layout
    std::vector<Spelled> tokens;
    uint64_t version = 0;
};
SpelledList g_spelled[2];  // [root_space]
uint64_t g_layout_version = 1;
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
    if (g_branch_batch) llama_batch_ext_free(g_branch_batch);
    if (g_branch_ctx) llama_free(g_branch_ctx);
    g_branch_batch = nullptr;
    g_branch_ctx = nullptr;
    std::vector<uint8_t>().swap(g_sequence);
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
    std::vector<float>().swap(g_branch_probs);
    for (SpelledList &list : g_spelled) list = SpelledList();
}

// The one run of the model for the text before the word: "English text:\n" followed by that
// text. A word token carries its leading space, so trailing spaces are left out of the prompt and
// asked of the first token instead (`root_space`). Returns what the model expects next, or null.
// Nothing is run if the same text was read before (the same word, a letter more). Call with
// g_mutex held.
const std::vector<float> *read_text(const std::string &context, const std::string &language, bool &root_space, Stats *stats,
                                    std::vector<llama_token> *prompt_tokens = nullptr) {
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
    if (prompt_tokens) *prompt_tokens = tokens;
    return &g_checkpoints[g_current].log_probs;
}

// One run of the model for several continuations of the prompt that was read last (g_current):
// each of `firsts` is given as the next token in a sequence of its own, all in one batch, and row
// i of g_branch_probs becomes what the model expects after firsts[i]; g_branch_ends[i] how likely
// the word ends with it. Runs in the branch context, into which the prompt's state is copied, so
// the main context is left as it was. Call with g_mutex held.
bool branch(const std::vector<llama_token> &firsts) {
    if (g_current < 0 || firsts.empty() || (int) firsts.size() > kBranches) return false;
    if (!g_branch_ctx) {
        llama_context_params params = llama_context_default_params();
        params.n_ctx = kContextSize;
        params.n_batch = kContextSize;
        params.n_ubatch = kContextSize / 2;
        params.n_seq_max = kBranches + 1;
        params.kv_unified = true;  // the branches share the text
        params.n_threads = llama_n_threads(g_ctx);
        params.n_threads_batch = llama_n_threads_batch(g_ctx);
        params.no_perf = true;
        g_branch_ctx = llama_init_from_model(g_model, params);
        if (!g_branch_ctx) return false;
        g_branch_batch = llama_batch_ext_init(g_branch_ctx);
        if (!g_branch_batch) {
            llama_free(g_branch_ctx);
            g_branch_ctx = nullptr;
            return false;
        }
    }
    llama_memory_t memory = llama_get_memory(g_branch_ctx);
    llama_memory_clear(memory, true);
    g_sequence.resize(llama_state_seq_get_size(g_ctx, 0));
    if (llama_state_seq_get_data(g_ctx, g_sequence.data(), g_sequence.size(), 0) != g_sequence.size() ||
        llama_state_seq_set_data(g_branch_ctx, g_sequence.data(), g_sequence.size(), 0) == 0)
        return false;
    const int position = (int) g_checkpoints[g_current].tokens.size();
    const int count = (int) firsts.size();
    for (int i = 0; i < count; i++) llama_memory_seq_cp(memory, 0, i + 1, -1, -1);
    llama_batch_ext_clear(g_branch_batch);
    bool ok = true;
    for (int i = 0; i < count && ok; i++) {
        const int32_t index = llama_batch_ext_add_token(g_branch_batch, i + 1, firsts[(size_t) i]);
        ok = index >= 0 && llama_batch_ext_set_pos(g_branch_batch, index, &position) && llama_batch_ext_set_output_logits(g_branch_batch, index, true);
    }
    ok = ok && llama_process(g_branch_ctx, LLAMA_PROCESS_TYPE_DECODE, g_branch_batch) == 0;
    if (ok) {
        g_branch_probs.resize((size_t) count * (size_t) g_vocab_size);
        g_branch_ends.resize((size_t) count);
        for (int i = 0; i < count; i++) {
            const float *logits = llama_get_logits_ith(g_branch_ctx, i);
            if (!logits) {
                ok = false;
                break;
            }
            // Normalized in one pass, which also sums the tokens that end the word.
            float high = -INFINITY;
            for (int t = 0; t < g_vocab_size; t++) high = std::max(high, logits[t]);
            float sum = 0, ends = 0;
            for (int t = 0; t < g_vocab_size; t++) {
                const float e = std::exp(logits[t] - high);
                sum += e;
                if (g_tokens[(size_t) t].flags & kEnds) ends += e;
            }
            const float normalizer = high + std::log(sum);
            float *row = g_branch_probs.data() + (size_t) i * (size_t) g_vocab_size;
            for (int t = 0; t < g_vocab_size; t++) row[t] = logits[t] - normalizer;
            g_branch_ends[(size_t) i] = std::log(std::max(ends / sum, 1e-30f));
        }
    }
    return ok;
}

// Whether a token can go on with a word already begun.
bool continues_word(const Token &token) {
    return (token.flags & kWord) && !(token.flags & kSpace);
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
void resample(const float *xs, const float *ys, int n, float *out_x, float *out_y, int count = kSwipePoints) {
    float length = 0;
    for (int i = 1; i < n; i++) length += std::hypot(xs[i] - xs[i - 1], ys[i] - ys[i - 1]);
    if (n == 1 || length <= 0) {
        for (int k = 0; k < count; k++) { out_x[k] = xs[0]; out_y[k] = ys[0]; }
        return;
    }
    const float step = length / (float) (count - 1);
    int segment = 1;
    float before = 0;  // length of the line up to the start of `segment`
    for (int k = 0; k < count; k++) {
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

// Where the swipe (`count` evenly spaced points) has passed the keys of `letters` in order, each
// within `tolerance`, or -1: the test for the first token of a longer word.
int passes(const float *xs, const float *ys, int count, const char32_t *letters, int length, float tolerance);

// ---- the swipe network ----

inline float log_add(float a, float b) {
    if (a < b) std::swap(a, b);
    const float d = b - a;
    if (d < -17.0f) return a;  // adds less than 1e-7
    // log(1 + e^d) for d in [-17, 0]: e^d from 2^(d/ln 2) built in the exponent bits, then log1p
    // by a short series around the midpoint is not precise enough, so use the library only here.
    return a + std::log1p(std::exp(d));
}

// The network's view of one swipe: for each of its steps, the log-probability of each key (index
// 1 + key in g_layout; 0 is "no key").
struct NetSwipe {
    std::vector<float> log_probs;
    int steps = 0, width = 0;  // width = 1 + keys
};

// Runs the network on a swipe (touch points in the keys' coordinates, times in ms). The letter area
// is the box around the letter keys; a key is as high as the distance between rows.
bool run_net(const std::vector<float> &xs, const std::vector<float> &ys, const std::vector<float> &ts, NetSwipe &out) {
    if (!g_net.ready() || g_layout.size() < 2) return false;
    float row = INFINITY;
    for (const KeyCenter &a : g_layout)
        for (const KeyCenter &b : g_layout) {
            const float dy = std::fabs(a.y - b.y);
            if (dy > g_key_width * 0.3f) row = std::min(row, dy);
        }
    if (!std::isfinite(row)) row = g_key_width * 1.4f;
    float x0 = INFINITY, y0 = INFINITY, x1 = -INFINITY, y1 = -INFINITY;
    for (const KeyCenter &key : g_layout) {
        x0 = std::min(x0, key.x - g_key_width / 2); x1 = std::max(x1, key.x + g_key_width / 2);
        y0 = std::min(y0, key.y - row / 2); y1 = std::max(y1, key.y + row / 2);
    }
    const float w = x1 - x0, h = y1 - y0;
    std::vector<bbswipe::SwipeKey> keys;
    for (const KeyCenter &key : g_layout) keys.push_back({(key.x - x0) / w, (key.y - y0) / h, g_key_width / 2 / w, row / 2 / h});
    std::vector<bbswipe::SwipePoint> trace;
    double t = 0;
    for (size_t i = 0; i < xs.size() && i < ys.size(); i++) {
        if (i < ts.size()) t = ts[i];
        else if (i > 0) t += std::hypot(xs[i] - xs[i - 1], ys[i] - ys[i - 1]) / g_key_width * 60.0;  // no times: a steady finger
        trace.push_back({(xs[i] - x0) / w, (ys[i] - y0) / h, t});
    }
    bbswipe::SwipeInput input;
    if (!g_net.buildInput(trace, keys, bbswipe::key_unit(keys), h / w, input) || !g_net.forward(input, out.log_probs)) return false;
    out.steps = g_net.steps();
    out.width = (int) keys.size() + 1;
    return true;
}

// The keys (index into g_layout) of `letters`, a doubled letter once. False if a letter has no key.
bool keys_of(const char32_t *letters, int length, int *keys, int &count) {
    count = 0;
    for (int i = 0; i < length; i++) {
        int k = -1;
        for (size_t j = 0; j < g_layout.size(); j++) if (g_layout[j].letter == letters[i]) { k = (int) j; break; }
        if (k < 0) return false;
        if (count > 0 && keys[count - 1] == k) continue;
        keys[count++] = k;
    }
    return count > 0;
}

// How likely the network finds that the swipe spells exactly these keys (`whole`), and that it
// begins with them (`begins`), natural log (connectionist temporal classification).
void spell(const NetSwipe &net, const int *keys, int count, float &whole, float &begins) {
    const int states = 2 * count + 1;  // "no key" before, between and after the keys
    float before[2 * kMaxKey + 1], after[2 * kMaxKey + 1];
    std::fill(before, before + states, -1e30f);
    begins = -1e30f;
    for (int t = 0; t < net.steps; t++) {
        const float *row = net.log_probs.data() + (size_t) t * net.width;
        for (int s = 0; s < states; s++) {
            const bool is_key = s & 1;
            const float in = t == 0 ? (s <= 1 ? 0.0f : -1e30f) : before[s];  // staying in this state
            float enter = -1e30f;  // arriving at this state from the one before
            if (t > 0 && s >= 1) enter = before[s - 1];
            if (t > 0 && is_key && s >= 2) enter = log_add(enter, before[s - 2]);  // keys never repeat here
            const float emit = row[is_key ? 1 + keys[s / 2] : 0];
            after[s] = log_add(in, enter) + emit;
            if (s == states - 2) begins = log_add(begins, (t == 0 ? (s == 1 ? 0.0f : -1e30f) : enter) + emit);
        }
        std::copy(after, after + states, before);
    }
    whole = log_add(before[states - 1], before[states - 2]);
}

// The tokens that can start a word, by their keys, so that tokens beginning with the same keys share
// the work of spell() (a trie walked in order). Made again when the layout changes.

const SpelledList &spelled(bool root_space) {
    SpelledList &list = g_spelled[root_space ? 1 : 0];
    if (list.version == g_layout_version) return list;
    list.keys.clear();
    list.tokens.clear();
    int keys[kMaxKey];
    int count = 0;
    for (llama_token id = 0; id < g_vocab_size; id++) {
        const Token &token = g_tokens[(size_t) id];
        if (!starts_word(token, root_space) || !keys_of(g_keys.data() + token.key, token.key_len, keys, count)) continue;
        list.tokens.push_back(Spelled{(uint32_t) list.keys.size(), (uint8_t) count, id});
        list.keys.insert(list.keys.end(), keys, keys + count);
    }
    const uint8_t *all = list.keys.data();
    std::sort(list.tokens.begin(), list.tokens.end(), [all](const Spelled &a, const Spelled &b) {
        return std::lexicographical_compare(all + a.keys, all + a.keys + a.length, all + b.keys, all + b.keys + b.length);
    });
    list.keys.shrink_to_fit();
    list.tokens.shrink_to_fit();
    list.version = g_layout_version;
    return list;
}

// spell() for every token that can start a word, sharing the work between tokens that begin with
// the same keys, and skipping all tokens that begin with keys the swipe begins with less likely
// than `floor` (natural log; whatever comes after cannot make that likelier). Calls
// found(id, whole, begins).
template <typename Found>
void spell_all(const NetSwipe &net, bool root_space, float floor, Found found) {
    const int steps = net.steps;
    // Per depth d (keys so far): the log-probabilities over the steps of having spelled d keys and
    // being on the last one (key row) or after it (gap row), and how likely the swipe begins with them.
    static std::vector<float> rows;
    rows.assign((size_t) (kMaxKey + 1) * 2 * steps, -1e30f);
    float begins_at[kMaxKey + 1];
    auto key_row = [&](int d) { return rows.data() + ((size_t) d * 2) * steps; };
    auto gap_row = [&](int d) { return rows.data() + ((size_t) d * 2 + 1) * steps; };
    {  // depth 0: nothing spelled yet, only "no key"
        float *gap = gap_row(0);
        float sum = 0;
        for (int t = 0; t < steps; t++) gap[t] = (sum += net.log_probs[(size_t) t * net.width]);
    }
    const SpelledList &list = spelled(root_space);
    std::vector<uint8_t> path;   // the keys of rows computed so far
    size_t dead = SIZE_MAX;      // keys beyond this depth need not be looked at: the prefix of that length is hopeless
    for (const Spelled &entry : list.tokens) {
        const uint8_t *keys = list.keys.data() + entry.keys;
        const size_t length = entry.length;
        size_t shared = 0;
        while (shared < path.size() && shared < length && path[shared] == keys[shared]) shared++;
        if (dead != SIZE_MAX && shared >= dead) continue;  // begins with the hopeless keys
        dead = SIZE_MAX;
        path.resize(shared);
        bool hopeless = false;
        for (size_t d = shared; d < length; d++) {
            const int k = 1 + keys[d];
            float *key = key_row((int) d + 1), *gap = gap_row((int) d + 1);
            const float *prev_key = key_row((int) d), *prev_gap = gap_row((int) d);
            float begins = -1e30f;
            for (int t = 0; t < steps; t++) {
                const float *row = net.log_probs.data() + (size_t) t * net.width;
                float enter;
                if (t == 0) enter = d == 0 ? 0.0f : -1e30f;
                else enter = d == 0 ? prev_gap[t - 1] : log_add(prev_gap[t - 1], prev_key[t - 1]);  // keys never repeat
                const float stay = t == 0 ? -1e30f : key[t - 1];
                key[t] = log_add(stay, enter) + row[k];
                begins = log_add(begins, enter + row[k]);
                gap[t] = (t == 0 ? -1e30f : log_add(gap[t - 1], key[t - 1])) + row[0];
            }
            begins_at[d + 1] = begins;
            path.push_back(keys[d]);
            if (begins < floor) {
                dead = d + 1;
                hopeless = true;
                break;
            }
        }
        if (hopeless) continue;
        const int n = (int) length;
        found(entry.id, log_add(key_row(n)[steps - 1], gap_row(n)[steps - 1]), begins_at[n]);
    }
}

int passes(const float *xs, const float *ys, int count, const char32_t *letters, int length, float tolerance) {
    int at = 0;
    for (int i = 0; i < length; i++) {
        const KeyCenter *key = key_of(letters[i]);
        if (!key) return false;
        while (at < count && std::hypot(xs[at] - key->x, ys[at] - key->y) > tolerance) at++;
        if (at == count) return -1;
    }
    return at;  // the point where the last key is passed
}

// Long typed words. When the typed letters are more than one token as the model would write them
// ("giraf" is "gir" + "af"), the tokens before the last are added to the prompt and read (one
// token or two on top of the saved state, and only when they change), and the words are what can
// follow them: "gir" + "affe". Adds them to `result`, best first among themselves. Call with
// g_mutex held.
void add_longer(const std::vector<llama_token> &prompt, const std::vector<float> &scores, bool root_space,
                const std::string &prefix, const std::u32string &typed, int limit, std::vector<std::u32string> &keys,
                std::vector<Candidate> &result, Stats *stats) {
    if (typed.empty()) return;
    const std::string text = (root_space ? " " : "") + prefix;
    std::vector<llama_token> pieces((size_t) kMaxKey + 4);
    const int count = llama_tokenize(g_vocab, text.data(), (int32_t) text.size(), pieces.data(), (int32_t) pieces.size(), false, false);
    if (count < 1) return;
    // The tokens before the last. If the typed letters are one token, that token, but only when it
    // leaves few words to offer ("tooth" before "toothbrush").
    if (count >= 2) pieces.resize((size_t) count - 1);
    else if (result.size() < 3) pieces.resize(1);
    else return;
    std::u32string stem_key;
    std::string stem_text;
    for (size_t i = 0; i < pieces.size(); i++) {
        const Token &token = g_tokens[(size_t) pieces[i]];
        if (i == 0 ? !starts_word(token, root_space) : !continues_word(token)) return;
        stem_key.append(g_keys.data() + token.key, token.key_len);
        stem_text.append(g_text.data() + token.text, token.text_len);
    }
    if (stem_key.size() > typed.size() || !std::equal(stem_key.begin(), stem_key.end(), typed.begin())) return;
    // Typed after the stem: an apostrophe calls for "'t" and the like, and words without one go.
    const std::string after = prefix.compare(0, stem_text.size(), stem_text) == 0 ? prefix.substr(stem_text.size()) : std::string();
    const bool apostrophe = after.compare(0, 1, "'") == 0 || after.compare(0, 3, "\xE2\x80\x99") == 0;
    if (apostrophe) {
        result.clear();
        keys.clear();
    }
    if (prompt.size() + pieces.size() > (size_t) kMaxPromptTokens) return;
    const float stem_score = scores[(size_t) pieces[0]];
    std::vector<llama_token> extended = prompt;
    extended.insert(extended.end(), pieces.begin(), pieces.end());
    const double started = now_ms();
    Stats inner;
    if (!read_prompt(extended, &inner)) return;
    if (stats) {
        stats->branches = inner.decoded_tokens;
        stats->branch_ms = now_ms() - started;
    }
    const std::vector<float> &next = g_checkpoints[g_current].log_probs;
    const std::u32string rest = typed.substr(stem_key.size());
    std::vector<llama_token> matches;
    for (llama_token id = 0; id < g_vocab_size; id++) {
        const Token &token = g_tokens[(size_t) id];
        if (!continues_word(token) || stem_key.size() + token.key_len <= typed.size() || stem_key.size() + token.key_len > kMaxKey) continue;
        if (apostrophe != ((token.flags & kApostrophe) != 0)) continue;
        if (!std::equal(rest.begin(), rest.end(), g_keys.data() + token.key)) continue;
        matches.push_back(id);
    }
    std::sort(matches.begin(), matches.end(), [&](llama_token a, llama_token b) { return next[(size_t) a] > next[(size_t) b]; });
    int added = 0;
    for (llama_token id : matches) {
        if (added >= limit || next[(size_t) id] < next[(size_t) matches[0]] - kWideWindow || stem_score + next[(size_t) id] < kLongerFloor) break;
        const Token &token = g_tokens[(size_t) id];
        std::u32string key = stem_key;
        key.append(g_keys.data() + token.key, token.key_len);
        if (std::find(keys.begin(), keys.end(), key) != keys.end()) continue;
        keys.push_back(key);
        result.push_back(Candidate{stem_text + std::string(g_text.data() + token.text, token.text_len), stem_score + next[(size_t) id]});
        added++;
    }
}

}  // namespace

bool load(const std::string &path, int threads, std::string &error) {
    std::lock_guard<std::mutex> lock(g_mutex);
    close_model();
#ifndef __ANDROID__
    if (const char *weight = getenv("BBNETWEIGHT")) kNetWeight = (float) atof(weight);  // for measuring
    if (const char *gate = getenv("BBNETGATE")) kNetGate = (float) atof(gate);
    if (const char *floor = getenv("BBNETFLOOR")) kNetFloor = (float) atof(floor);
    if (const char *branches = getenv("BBBRANCHES")) g_branch_count = std::max(0, std::min(kBranches, atoi(branches)));  // for measuring
#endif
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
    std::vector<llama_token> prompt_tokens;
    const std::vector<float> *answer = read_text(context, language, root_space, stats, &prompt_tokens);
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
    add_longer(prompt_tokens, scores, root_space, prefix, typed, limit, keys, result, stats);
    return result;
}

void set_keys(const std::vector<KeyPosition> &keys, float key_width) {
    std::lock_guard<std::mutex> lock(g_mutex);
    std::vector<char32_t> letters_before;
    for (const KeyCenter &key : g_layout) letters_before.push_back(key.letter);
    g_layout.clear();
    std::vector<char32_t> letters;
    for (const KeyPosition &key : keys) {
        const char32_t letter = fold(key.letter);
        if (is_letter(letter) && !key_of(letter)) {
            g_layout.push_back(KeyCenter{letter, key.x, key.y});
            letters.push_back(letter);
        }
    }
    g_key_width = key_width;
    if (letters != letters_before) g_layout_version++;  // the tokens' keys are numbered by this order
}

bool load_swipe_model(const std::string &path) {
    std::lock_guard<std::mutex> lock(g_mutex);
    return g_net.load(path);
}

bool load_swipe_model(const std::vector<uint8_t> &bytes) {
    std::lock_guard<std::mutex> lock(g_mutex);
    return g_net.loadBytes(bytes);
}

namespace {

// swipe() with the network: the same steps, with the network's score in place of the shape match.
// Call with g_mutex held.
std::vector<Candidate> swipe_by_net(const NetSwipe &net, const std::vector<float> &scores, bool root_space, float end_x,
                                    float end_y, float start_x, float start_y, bool finished, int limit, Stats *stats) {
    const double matching = now_ms();
    const float reach = kSwipeReach * g_key_width;
    auto near = [&](const KeyCenter *key, float x, float y) { return key && std::hypot(key->x - x, key->y - y) <= reach; };
    struct Match {
        llama_token id;
        llama_token second;  // -1: a word of one token
        float score;
    };
    std::vector<Match> matches, firsts;
    int keys[kMaxKey * 2];
    int count = 0;
    float whole = 0, begins = 0;
    (void) start_x; (void) start_y;
    spell_all(net, root_space, kNetFloor, [&](llama_token id, float whole, float begins) {
        const Token &token = g_tokens[(size_t) id];
        const float model = scores[(size_t) id];
        if (token.key_len >= 2) matches.push_back(Match{id, -1, model + kNetWeight * whole});
        if (token.key_len < kMaxKey - 1) firsts.push_back(Match{id, -1, model + kNetWeight * begins});
    });
    if (stats) stats->filter_ms = now_ms() - matching;

    const double branching = now_ms();
    float best_whole = -INFINITY, best_first = -INFINITY;
    for (const Match &match : matches) best_whole = std::max(best_whole, match.score);
    for (const Match &first : firsts) best_first = std::max(best_first, first.score);
    if (!finished || best_first <= best_whole + kNetGate) firsts.clear();
    std::sort(firsts.begin(), firsts.end(), [](const Match &a, const Match &b) { return a.score > b.score; });
    if ((int) firsts.size() > g_branch_count) firsts.resize((size_t) g_branch_count);
    std::vector<llama_token> ids;
    for (const Match &first : firsts) ids.push_back(first.id);
    std::vector<char32_t> end_letters;
    for (const KeyCenter &key : g_layout) if (near(&key, end_x, end_y)) end_letters.push_back(key.letter);
    if (!ids.empty() && branch(ids)) {
        if (stats) stats->branches = (int) ids.size();
        char32_t letters[kMaxKey * 2];
        for (size_t b = 0; b < ids.size(); b++) {
            const float *next = g_branch_probs.data() + b * (size_t) g_vocab_size;
            for (Match &match : matches) if (match.id == ids[b] && match.second < 0) match.score += g_branch_ends[b];
            const Token &first = g_tokens[(size_t) ids[b]];
            std::copy(g_keys.data() + first.key, g_keys.data() + first.key + first.key_len, letters);
            for (llama_token id = 0; id < g_vocab_size; id++) {
                const Token &token = g_tokens[(size_t) id];
                if (next[id] < kSecondFloor || !continues_word(token) || first.key_len + token.key_len > kMaxKey) continue;
                const char32_t *second = g_keys.data() + token.key;
                if (token.key_len == 0 || std::find(end_letters.begin(), end_letters.end(), second[token.key_len - 1]) == end_letters.end()) continue;
                std::copy(second, second + token.key_len, letters + first.key_len);
                if (!keys_of(letters, first.key_len + token.key_len, keys, count)) continue;
                spell(net, keys, count, whole, begins);
                matches.push_back(Match{ids[b], id, scores[(size_t) ids[b]] + next[id] + kNetWeight * whole});
            }
        }
    }
    if (stats) stats->branch_ms = now_ms() - branching;

    std::sort(matches.begin(), matches.end(), [](const Match &a, const Match &b) { return a.score > b.score; });
    std::vector<Candidate> result;
    std::vector<std::u32string> seen;
    for (const Match &match : matches) {
        if ((int) result.size() >= limit) break;
        const Token &token = g_tokens[(size_t) match.id];
        std::u32string key(g_keys.data() + token.key, token.key_len);
        std::string text(g_text.data() + token.text, token.text_len);
        if (match.second >= 0) {
            const Token &second = g_tokens[(size_t) match.second];
            key.append(g_keys.data() + second.key, second.key_len);
            text.append(g_text.data() + second.text, second.text_len);
        }
        if (std::find(seen.begin(), seen.end(), key) != seen.end()) continue;  // "The" and "the"
        seen.push_back(key);
        result.push_back(Candidate{text, match.score});
    }
    return result;
}

}  // namespace

std::vector<Candidate> swipe(const std::string &context, const std::string &language, const std::vector<float> &xs,
                             const std::vector<float> &ys, const std::vector<float> &ts, bool finished, int limit, Stats *stats) {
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
    NetSwipe net;
    if (getenv("BBNONET") == nullptr && run_net(xs, ys, ts, net))
        return swipe_by_net(net, scores, root_space, end_x, end_y, start_x, start_y, finished, limit, stats);

    // How far the swipe strays from the line through the keys of `letters`, in key widths (mean
    // square over the points); negative if a letter has no key.
    float path_x[kMaxKey], path_y[kMaxKey], word_x[kSwipePoints], word_y[kSwipePoints];
    auto spread_of = [&](const char32_t *letters, int length) -> float {
        int points = 0;
        for (int i = 0; i < length; i++) {
            const KeyCenter *key = key_of(letters[i]);
            if (!key) return -1;
            if (points > 0 && path_x[points - 1] == key->x && path_y[points - 1] == key->y) continue;  // a doubled letter
            path_x[points] = key->x;
            path_y[points] = key->y;
            points++;
        }
        resample(path_x, path_y, points, word_x, word_y);
        float spread = 0;
        for (int k = 0; k < kSwipePoints; k++) {
            const float dx = (swipe_x[k] - word_x[k]) / g_key_width, dy = (swipe_y[k] - word_y[k]) / g_key_width;
            spread += dx * dx + dy * dy;
        }
        return spread / kSwipePoints;
    };
    auto near = [&](const KeyCenter *key, float x, float y) { return key && std::hypot(key->x - x, key->y - y) <= reach; };

    struct Match {
        llama_token id;
        llama_token second;  // -1: a word of one token
        float score;
        float fit = 0;       // the shape mismatch alone
    };
    std::vector<Match> matches;
    // Words of one token: the swipe starts near the first key and ends near the last.
    std::vector<Match> firsts;  // first tokens of longer words: the swipe passes their keys
    constexpr int kDense = 2 * kSwipePoints;
    float dense_x[kDense], dense_y[kDense];
    resample(xs.data(), ys.data(), n, dense_x, dense_y, kDense);
    for (llama_token id = 0; id < g_vocab_size; id++) {
        const Token &token = g_tokens[(size_t) id];
        if (!starts_word(token, root_space)) continue;
        const char32_t *letters = g_keys.data() + token.key;
        if (!near(key_of(letters[0]), start_x, start_y)) continue;
        if (token.key_len >= 2 && near(key_of(letters[token.key_len - 1]), end_x, end_y)) {
            const float spread = spread_of(letters, token.key_len);
            if (spread >= 0) matches.push_back(Match{id, -1, scores[(size_t) id] - kSwipeShape * spread, spread});
        }
        // A first token of a longer word: the swipe passes its keys in order and goes on well past
        // the last one. The more of the swipe it accounts for, the better.
        if (token.key_len < kMaxKey - 1) {
            const int at = passes(dense_x, dense_y, kDense, letters, token.key_len, kSwipeFollow * g_key_width);
            if (at > 0 && at < kDense * 4 / 5) {
                // How well the token's keys match the swipe up to there, as for whole words.
                float part_x[kSwipePoints], part_y[kSwipePoints];
                resample(dense_x, dense_y, at + 1, part_x, part_y);
                int points = 0;
                for (int i = 0; i < token.key_len; i++) {
                    const KeyCenter *key = key_of(letters[i]);
                    if (points > 0 && path_x[points - 1] == key->x && path_y[points - 1] == key->y) continue;
                    path_x[points] = key->x;
                    path_y[points] = key->y;
                    points++;
                }
                resample(path_x, path_y, points, word_x, word_y);
                float spread = 0;
                for (int k = 0; k < kSwipePoints; k++) {
                    const float dx = (part_x[k] - word_x[k]) / g_key_width, dy = (part_y[k] - word_y[k]) / g_key_width;
                    spread += dx * dx + dy * dy;
                }
                spread /= kSwipePoints;
                const float covered = (float) at / (float) (kDense - 1);  // share of the swipe it accounts for
                firsts.push_back(Match{id, -1, scores[(size_t) id] + kStemCover * covered - kSwipeShape * spread});
            }
        }
    }
    if (stats) stats->filter_ms = now_ms() - matching;

    // Words of two tokens: the likeliest first tokens are tried in one batch (see branch()). The
    // same run tells how likely each of them is a whole word, which keeps word pieces ("gir") from
    // being entered as words.
    const double branching = now_ms();
    float best_fit = INFINITY, best_score = -INFINITY;
    for (const Match &match : matches) {
        if (match.score > best_score) {
            best_score = match.score;
            best_fit = match.fit;
        }
    }
    if (!finished || best_fit <= kSwipeGate) firsts.clear();
    std::sort(firsts.begin(), firsts.end(), [](const Match &a, const Match &b) { return a.score > b.score; });
    if ((int) firsts.size() > g_branch_count) firsts.resize((size_t) g_branch_count);
    std::vector<llama_token> ids;
    for (const Match &first : firsts) ids.push_back(first.id);

    // Which letters' keys are near the end of the swipe, for the quick test of second tokens.
    std::vector<char32_t> end_letters;
    for (const KeyCenter &key : g_layout) if (near(&key, end_x, end_y)) end_letters.push_back(key.letter);
    if (!ids.empty() && branch(ids)) {
        if (stats) stats->branches = (int) ids.size();
        char32_t letters[kMaxKey];
        for (size_t b = 0; b < ids.size(); b++) {
            const float *next = g_branch_probs.data() + b * (size_t) g_vocab_size;
            const float end = g_branch_ends[b];
            for (Match &match : matches) if (match.id == ids[b] && match.second < 0) match.score += end;
            const Token &first = g_tokens[(size_t) ids[b]];
            std::copy(g_keys.data() + first.key, g_keys.data() + first.key + first.key_len, letters);
            for (llama_token id = 0; id < g_vocab_size; id++) {
                const Token &token = g_tokens[(size_t) id];
                if (next[id] < kSecondFloor || !continues_word(token) || first.key_len + token.key_len > kMaxKey) continue;
                const char32_t *second = g_keys.data() + token.key;
                if (token.key_len == 0 || std::find(end_letters.begin(), end_letters.end(), second[token.key_len - 1]) == end_letters.end()) continue;
                std::copy(second, second + token.key_len, letters + first.key_len);
                const float spread = spread_of(letters, first.key_len + token.key_len);
                if (spread >= 0) matches.push_back(Match{ids[b], id, scores[(size_t) ids[b]] + next[id] - kSwipeShape * spread, spread});
            }
        }
    }
    if (stats) stats->branch_ms = now_ms() - branching;

    std::sort(matches.begin(), matches.end(), [](const Match &a, const Match &b) { return a.score > b.score; });
    std::vector<std::u32string> keys;
    for (const Match &match : matches) {
        if ((int) result.size() >= limit) break;
        const Token &token = g_tokens[(size_t) match.id];
        std::u32string key(g_keys.data() + token.key, token.key_len);
        std::string text(g_text.data() + token.text, token.text_len);
        if (match.second >= 0) {
            const Token &second = g_tokens[(size_t) match.second];
            key.append(g_keys.data() + second.key, second.key_len);
            text.append(g_text.data() + second.text, second.text_len);
        }
        if (std::find(keys.begin(), keys.end(), key) != keys.end()) continue;  // "The" and "the"
        keys.push_back(key);
        result.push_back(Candidate{text, match.score});
    }
    return result;
}

}  // namespace bbllama

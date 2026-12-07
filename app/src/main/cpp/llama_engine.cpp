// Word prediction with a language model run by llama.cpp. Not part of the original app.
//
// The model is never asked to "chat". It is given the text before the cursor as plain text to
// continue, and the engine reads off how likely each vocabulary token is to come next. A word is
// one or more tokens, so candidates are found by a small best-first search: start from the tokens
// that agree with the letters typed so far, let the model continue the most promising partial
// words, and record a word whenever the model says it is likely to end there.
//
// The approach (plain-text prompt, search over tokens constrained by the typed letters, snapshots
// of the model state so the text before the cursor is evaluated only once) follows the Lokey
// keyboard, https://github.com/Ninnix/lokey, Copyright (c) 2026 Nicolo' D'Evangelista, MIT
// License; see THIRD_PARTY_NOTICES.md.

#include "llama_engine.h"

#include <algorithm>
#include <atomic>
#include <chrono>
#include <cmath>
#include <cstdint>
#include <cstring>
#include <map>
#include <mutex>

#include "llama.h"

#ifdef __ANDROID__
#include <android/log.h>
#endif

namespace bbllama {
namespace {

constexpr int kContextSize = 256;      // tokens the model can hold: prompt plus one word
constexpr int kMaxPromptTokens = 224;
constexpr int kMaxPathTokens = 8;      // longest word, in tokens
constexpr int kMaxKey = 32;            // longest word, in letters
constexpr int kRootPaths = 24;         // first tokens considered
constexpr int kChildPaths = 4;         // continuations considered per partial word
constexpr int kQueue = 32;
constexpr int kMaxExpansions = 48;    // partial words the model is asked to continue per call
constexpr int kMaxVisits = 400;       // partial words looked at per call, remembered ones included
constexpr int kMemoPaths = 160;       // partial words remembered per prompt
constexpr float kMemoFloor = -12.0f;  // continuations less likely than e^-12 are not remembered
constexpr int kCheckpoints = 2;      // prompts whose model state is kept (about 20 MB each): this word's and the last
constexpr float kEditPenalty = 6.0f;   // a typing error makes a word e^6 (about 400) times less likely
constexpr float kMinEndProbability = 0.1f;
constexpr float kScoreWindow = 6.0f;   // candidates this much below the best one are dropped
// The keyboard shows words on the key of their next letter, one word per key. Once the likeliest
// words are found, and only during the first kSpareShare of the time allowed, the search goes on
// for words that continue with a letter none of the words found so far continues with. Up to
// kExtraWords of them are offered, down to kWideWindow below the best word if the model is at
// least kSureExtra sure they are whole words (that far down it also makes up words).
constexpr double kSpareShare = 1.0 / 3;
constexpr float kWideWindow = 10.0f;
constexpr int kExtraWords = 4;
constexpr double kSureExtra = 0.5;
// A word is offered together with the word after it ("of the") when the model gives that next
// word at least this probability. It comes from the run that confirmed the first word.
constexpr double kPhraseProbability = 0.5;
constexpr int kMaxPhrases = 2;
// A word the model was this sure had ended (see g_word_end) is taken for ended the next time too.
constexpr double kSureEnd = 0.97;
constexpr size_t kMaxWordEnds = 20000;
// Phrases: tokens the model may add to one, and the length in bytes from which no word is added.
constexpr int kMaxPhraseTokens = 14;
constexpr size_t kPhraseLength = 18;   // the panel shows about 24 letters
// A phrase that does not reach the end of its sentence is cut after the last word that the model
// thinks could well be followed by a punctuation mark: "can help me", not "can help me with the".
// Failing that, after the word where a mark is likeliest, if it is likely enough.
constexpr double kPhrasePause = 0.08;
constexpr double kPhraseWeakPause = 0.02;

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

// What the model said after one partial word, kept so that the next letter typed of the same word
// continues the search instead of repeating it.
struct Memo {
    float log_end = -INFINITY;                         // log probability that the word ends here
    std::vector<std::pair<llama_token, float>> next;   // tokens that can continue it, with log probability
    llama_token follow = -1;                           // the likeliest first token of the next word
    float follow_score = -INFINITY;                    // and its log probability
};

struct Checkpoint {
    std::vector<llama_token> tokens;  // the prompt
    std::vector<uint8_t> state;       // model memory after reading it
    std::vector<float> log_probs;     // what the model expects next
    std::map<std::vector<llama_token>, Memo> memo;
    std::map<std::string, float> typed_scores;  // typed letters as a word of their own: its score, or -inf
    uint64_t used = 0;
};

struct Path {
    llama_token tokens[kMaxPathTokens];
    int count = 0;
    char32_t key[kMaxKey + 1];
    int key_len = 0;
    std::string text;
    float score = 0;
    int edits = 0;  // typing errors already certain, whatever letters follow
    // Set when the word was reported without asking the model (see g_word_end): the path then
    // waits in case there is time for longer words, which have at most e^rest of its likelihood.
    bool assumed = false;
    float rest = 0;
};

struct Found {
    std::u32string key;
    Candidate candidate;
    std::vector<llama_token> tokens;
    float log_end = 0;  // log probability that the word ends here
};

// Words (as their tokens) that the model, when last asked, was almost sure ended there, with the
// log of that probability. One run of the model gives the likely next tokens all at once, but not
// whether each is a whole word or the start of a longer one; finding that out takes a run per
// token. For whole words the answer hardly depends on the text before, so it is remembered here
// and the next time such a word comes up it is reported without that run.
std::map<std::vector<llama_token>, float> g_word_end;

std::mutex g_mutex;
std::atomic<bool> g_cancel{false};
// The same for phrases(), which cannot use g_cancel: the word search it begins with clears that.
std::atomic<bool> g_phrase_cancel{false};
std::atomic<bool> g_searching{false};

llama_model *g_model = nullptr;
llama_context *g_ctx = nullptr;
llama_batch_ext *g_batch = nullptr;
const llama_vocab *g_vocab = nullptr;
int g_vocab_size = 0;
std::vector<Token> g_tokens;
std::vector<char> g_text;
std::vector<char32_t> g_keys;
std::vector<llama_token> g_end_tokens;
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

bool abort_callback(void *) {
    // Only the search is interrupted. Reading the text before the cursor always finishes: the next
    // key press needs the same result.
    return g_searching.load() && g_cancel.load();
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
    g_end_tokens.clear();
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
    for (llama_token id = 0; id < g_vocab_size; id++) {
        if (g_tokens[(size_t) id].flags & kEnds) g_end_tokens.push_back(id);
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
    saved.memo.clear();
    saved.typed_scores.clear();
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

// How many typing errors separate a word (or the beginning of one) from the typed letters.
// With finished false the word may still grow, so only what is there is compared.
int distance(const char32_t *word, int n, const char32_t *typed, int m, int max_edits, bool finished) {
    if (max_edits == 0) {
        if (finished && n < m) return 1;
        const int common = n < m ? n : m;
        for (int i = 0; i < common; i++) if (word[i] != typed[i]) return 1;
        return 0;
    }
    // The first letter is taken as typed correctly.
    if (n > 0 && m > 0 && word[0] != typed[0]) return max_edits + 1;
    static thread_local int d[kMaxKey + 2][kMaxKey + 2];
    for (int j = 0; j <= m; j++) d[0][j] = j;
    int best = kMaxKey * 2;
    for (int i = 1; i <= n; i++) {
        d[i][0] = i;
        for (int j = 1; j <= m; j++) {
            int value = std::min(d[i - 1][j] + 1, d[i][j - 1] + 1);
            value = std::min(value, d[i - 1][j - 1] + (word[i - 1] != typed[j - 1] ? 1 : 0));
            if (i > 1 && j > 1 && word[i - 1] == typed[j - 2] && word[i - 2] == typed[j - 1]) value = std::min(value, d[i - 2][j - 2] + 1);
            d[i][j] = value;
        }
        if (i >= m - 1 && d[i][m] < best) best = d[i][m];  // the typed letters against a beginning of the word
    }
    if (finished && n <= m) return d[n][m];
    if (n < m) for (int j = 0; j <= m; j++) if (d[n][j] < best) best = d[n][j];
    return best;
}

void keep_found(std::vector<Found> &found, const Path &path, float score, int edits, float log_end) {
    if (!std::isfinite(score) || path.key_len == 0) return;
    const std::u32string key(path.key, (size_t) path.key_len);
    const std::vector<llama_token> tokens(path.tokens, path.tokens + path.count);
    for (Found &entry : found) {
        if (entry.key == key) {
            if (entry.candidate.score < score) {
                entry.candidate = Candidate{path.text, score, edits};
                entry.tokens = tokens;
                entry.log_end = log_end;
            }
            return;
        }
    }
    found.push_back(Found{key, Candidate{path.text, score, edits}, tokens, log_end});
}

// The letter a word goes on with after the typed ones: the key it is shown on. 0 if there is none.
char32_t next_letter(const std::u32string &key, int typed_len) {
    return (int) key.size() > typed_len ? key[(size_t) typed_len] : 0;
}

bool extend(Path &path, llama_token id, float score, int edits) {
    const Token &token = g_tokens[(size_t) id];
    if (path.count >= kMaxPathTokens || path.key_len + token.key_len > kMaxKey) return false;
    path.tokens[path.count++] = id;
    std::memcpy(path.key + path.key_len, g_keys.data() + token.key, token.key_len * sizeof(char32_t));
    path.key_len += token.key_len;
    path.text.append(g_text.data() + token.text, token.text_len);
    path.score = score;
    path.edits = edits;
    return true;
}

struct Step {
    llama_token id;
    float score;
    int edits;
};

// Adds a token to the best `limit` that can come next in a word, if it agrees with the typed letters.
void consider(const Path &path, llama_token id, float score, const char32_t *typed, int typed_len, int max_edits,
              bool root, bool root_space, Step *steps, int &count, int limit) {
    const Token &token = g_tokens[(size_t) id];
    if (!(token.flags & kWord)) return;
    if (count == limit && score <= steps[count - 1].score) return;
    if (root) {
        if (((token.flags & kSpace) != 0) != root_space || (token.flags & kApostrophe)) return;
    } else if (token.flags & kSpace) {
        return;
    }
    const int key_len = path.key_len + token.key_len;
    if (key_len > kMaxKey) return;
    char32_t key[kMaxKey + 1];
    std::memcpy(key, path.key, (size_t) path.key_len * sizeof(char32_t));
    std::memcpy(key + path.key_len, g_keys.data() + token.key, token.key_len * sizeof(char32_t));
    const bool finished = (token.flags & kTail) != 0;
    if (finished && key_len == 0) return;
    const int edits = distance(key, key_len, typed, typed_len, max_edits, finished);
    if (edits > max_edits) return;
    int at = count < limit ? count++ : limit - 1;
    while (at > 0 && steps[at - 1].score < score) {
        steps[at] = steps[at - 1];
        at--;
    }
    steps[at] = Step{id, score, edits};
}

float priority(const Path &path, int typed_len) {
    // Reach the typed letters first; words are still ranked by their probability alone.
    return path.score + path.rest - kEditPenalty * (float) path.edits + 1.5f * (float) std::min(path.key_len, typed_len);
}

void push(std::vector<Path> &queue, const Path &path, int typed_len) {
    const float value = priority(path, typed_len);
    if ((int) queue.size() == kQueue) {
        if (priority(queue.back(), typed_len) >= value) return;
        queue.pop_back();
    }
    auto at = queue.begin();
    while (at != queue.end() && priority(*at, typed_len) >= value) ++at;
    queue.insert(at, path);
}

std::vector<llama_token> g_pause_tokens;  // tokens that begin with a punctuation mark; filled when first needed

std::string g_device;  // the accelerator the loaded model runs on, empty for the CPU alone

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
    std::vector<llama_token>().swap(g_end_tokens);
    g_word_end.clear();
    std::vector<llama_token>().swap(g_pause_tokens);
}

}  // namespace

std::string device() {
    std::lock_guard<std::mutex> lock(g_mutex);
    return g_model ? g_device : std::string();
}

bool load(const std::string &path, int threads, bool accelerate, std::string &error) {
    std::lock_guard<std::mutex> lock(g_mutex);
    close_model();
    if (!g_backend_ready) {
        llama_log_set(log_callback, nullptr);
        llama_backend_init();
        g_backend_ready = true;
    }
    // One accelerator at most: the first graphics or neural processor a back end reports.
    ggml_backend_dev_t devices[2] = {nullptr, nullptr};
    g_device.clear();
    for (size_t i = 0; accelerate && !devices[0] && i < ggml_backend_dev_count(); i++) {
        ggml_backend_dev_t device = ggml_backend_dev_get(i);
        const enum ggml_backend_dev_type type = ggml_backend_dev_type(device);
        if (type != GGML_BACKEND_DEVICE_TYPE_GPU && type != GGML_BACKEND_DEVICE_TYPE_IGPU) continue;
        devices[0] = device;
        const char *name = ggml_backend_dev_description(device);
        g_device = name && *name ? name : ggml_backend_dev_name(device);
    }
    if (accelerate && !devices[0]) {
        // Not on the CPU instead: the caller has a library built for that.
        error = "no graphics or neural processor that llama.cpp can use";
        return false;
    }
    llama_model_params model_params = llama_model_default_params();
    model_params.devices = devices[0] ? devices : nullptr;
    model_params.n_gpu_layers = devices[0] ? -1 : 0;
    g_model = llama_model_load_from_file(path.c_str(), model_params);
    if (!g_model) {
        g_device.clear();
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
    context_params.abort_callback = abort_callback;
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
    cancel();
    std::lock_guard<std::mutex> lock(g_mutex);
    close_model();
}

bool is_loaded() {
    std::lock_guard<std::mutex> lock(g_mutex);
    return g_ctx != nullptr;
}

void cancel() {
    g_cancel.store(true);
    g_phrase_cancel.store(true);
}

std::vector<Candidate> complete(const std::string &context, const std::string &language,
                                const std::string &prefix, int max_edits, int limit, int budget_ms,
                                Stats *stats) {
    std::vector<Candidate> result;
    std::lock_guard<std::mutex> lock(g_mutex);
    g_cancel.store(false);
    if (!g_ctx) return result;
    const double started = now_ms();

    // "English text:\n" followed by the text before the word. A word token carries its leading
    // space, so trailing spaces are left out of the prompt and asked of the first token instead.
    std::string prompt = language + " text:\n" + context;
    size_t end = prompt.size();
    while (end > 0 && (prompt[end - 1] == ' ' || prompt[end - 1] == '\t')) end--;
    const bool root_space = end < prompt.size();
    prompt.resize(end);

    std::vector<llama_token> tokens((size_t) kMaxPromptTokens);
    const int n = llama_tokenize(g_vocab, prompt.data(), (int32_t) prompt.size(), tokens.data(), kMaxPromptTokens, true, false);
    if (n <= 0) return result;  // empty, or longer than the model is given room for
    tokens.resize((size_t) n);
    if (stats) stats->context_tokens = n;
    if (!read_prompt(tokens, stats)) return result;
    const int base = g_current;
    const std::vector<float> &base_scores = g_checkpoints[base].log_probs;
    const double searching = now_ms();
    if (stats) stats->context_ms = searching - started;

    std::u32string typed_chars;
    if (!decode_utf8(prefix, typed_chars)) return result;
    char32_t typed[kMaxKey + 1];
    int typed_len = 0;
    for (char32_t c : typed_chars) {
        if (is_apostrophe(c)) continue;
        if (typed_len == kMaxKey) return result;
        typed[typed_len++] = fold(c);
    }
    if (typed_len < 3) max_edits = 0;

    std::vector<Found> found;
    std::vector<Path> queue;
    Step steps[kRootPaths];
    const Path empty{};
    int count = 0;
    for (llama_token id = 0; id < g_vocab_size; id++) {
        consider(empty, id, base_scores[(size_t) id], typed, typed_len, max_edits, true, root_space, steps, count, kRootPaths);
    }
    for (int i = 0; i < count; i++) {
        Path path;
        if (!extend(path, steps[i].id, steps[i].score, steps[i].edits)) continue;
        if (g_tokens[(size_t) steps[i].id].flags & kTail) keep_found(found, path, path.score - kEditPenalty * (float) steps[i].edits, steps[i].edits, 0);
        else push(queue, path, typed_len);
    }

    g_searching.store(true);
    std::map<std::vector<llama_token>, Memo> &memo = g_checkpoints[base].memo;
    llama_token decoded[kMaxPathTokens];
    int decoded_count = 0;
    bool intact = true;  // the model memory is the prompt followed by `decoded`
    const double deadline = searching + budget_ms;
    const double spare_until = searching + budget_ms * kSpareShare;
    int expansions = 0;
    std::vector<float> scores;
    for (int visits = 0; !queue.empty() && visits < kMaxVisits; visits++) {
        // Stop when nothing still waiting can change the answer: a partial word never becomes
        // more likely by growing.
        float waiting = -INFINITY;
        for (const Path &path : queue) waiting = std::max(waiting, path.score + path.rest - kEditPenalty * (float) path.edits);
        scores.clear();
        for (const Found &entry : found) scores.push_back(entry.candidate.score);
        std::sort(scores.begin(), scores.end(), std::greater<float>());
        const bool core_done = (!scores.empty() && waiting < scores.front() - kScoreWindow)
                || ((int) scores.size() >= limit && waiting <= scores[(size_t) limit - 1]);
        size_t pick = 0;
        if (core_done) {
            // The likeliest words are found. With time to spare, look for a word for a key that
            // has none yet, and then at what follows the best word (see kPhraseProbability).
            if (now_ms() >= spare_until) break;
            pick = queue.size();
            const Found *best = nullptr;
            for (const Found &entry : found) {
                if (entry.candidate.edits == 0 && (!best || entry.candidate.score > best->candidate.score)) best = &entry;
            }
            for (size_t i = 0; i < queue.size() && pick == queue.size(); i++) {
                const Path &waiter = queue[i];
                if (waiter.key_len <= typed_len || waiter.score + waiter.rest - kEditPenalty * (float) waiter.edits < scores.front() - kWideWindow) continue;
                bool taken = false;
                for (const Found &entry : found) taken = taken || next_letter(entry.key, typed_len) == waiter.key[typed_len];
                if (!taken) pick = i;
            }
            for (size_t i = 0; best && !memo.count(best->tokens) && i < queue.size() && pick == queue.size(); i++) {
                const Path &waiter = queue[i];
                if (waiter.assumed && waiter.count == (int) best->tokens.size() && std::equal(best->tokens.begin(), best->tokens.end(), waiter.tokens)) pick = i;
            }
            if (pick == queue.size()) break;
        }

        const Path path = queue[pick];
        queue.erase(queue.begin() + (std::ptrdiff_t) pick);
        const std::vector<llama_token> path_tokens(path.tokens, path.tokens + path.count);
        Memo fresh;
        const Memo *known = nullptr;
        auto remembered = memo.find(path_tokens);
        if (remembered != memo.end()) {
            known = &remembered->second;
        } else {
            if (!path.assumed && path.key_len >= typed_len) {
                const auto sure = g_word_end.find(path_tokens);
                if (sure != g_word_end.end()) {
                    const int edits = distance(path.key, path.key_len, typed, typed_len, max_edits, true);
                    if (edits <= max_edits) keep_found(found, path, path.score + sure->second - kEditPenalty * (float) edits, edits, sure->second);
                    Path later = path;
                    later.assumed = true;
                    later.rest = std::max(-20.0f, (float) std::log1p(-std::exp((double) sure->second)));
                    push(queue, later, typed_len);
                    continue;
                }
            }
            if (expansions >= kMaxExpansions || g_cancel.load() || now_ms() >= deadline) break;
            expansions++;
            int reused = 0;
            if (intact && decoded_count <= path.count && std::equal(decoded, decoded + decoded_count, path.tokens)) reused = decoded_count;
            if (reused == 0 && decoded_count > 0 && !restore(base)) { intact = false; break; }
            const float *logits = reused < path.count ? feed(path.tokens + reused, path.count - reused, n + reused) : nullptr;
            if (!logits) {
                // Interrupted by the next key press (or failed). Go back to the prompt rather than
                // forget it: the next search starts from the same text.
                if (restore(base)) decoded_count = 0;
                else intact = false;
                break;
            }
            std::memcpy(decoded, path.tokens, (size_t) path.count * sizeof(llama_token));
            decoded_count = path.count;
            const float normalizer = log_sum_exp(logits);
            double ending = 0;
            for (llama_token id : g_end_tokens) ending += std::exp((double) (logits[id] - normalizer));
            fresh.log_end = ending > 0 ? (float) std::log(ending) : -INFINITY;
            if (ending < kSureEnd) g_word_end.erase(path_tokens);
            else if (g_word_end.size() < kMaxWordEnds || g_word_end.count(path_tokens)) g_word_end[path_tokens] = fresh.log_end;
            for (llama_token id = 0; id < g_vocab_size; id++) {
                const uint8_t flags = g_tokens[(size_t) id].flags;
                if (!(flags & kWord)) continue;
                const float score = logits[id] - normalizer;
                if (flags & kSpace) {
                    if (!(flags & (kTail | kApostrophe)) && score > fresh.follow_score) {
                        fresh.follow = id;
                        fresh.follow_score = score;
                    }
                } else if (path.count < kMaxPathTokens && score > kMemoFloor) {
                    fresh.next.emplace_back(id, score);
                }
            }
            if ((int) memo.size() < kMemoPaths) known = &memo.emplace(path_tokens, std::move(fresh)).first->second;
            else known = &fresh;
        }

        // The word as it stands: how likely is it to end here?
        const int edits = distance(path.key, path.key_len, typed, typed_len, max_edits, true);
        if (edits <= max_edits && known->log_end >= std::log(kMinEndProbability)) {
            keep_found(found, path, path.score + known->log_end - kEditPenalty * (float) edits, edits, known->log_end);
        }
        count = 0;
        for (const auto &next : known->next) {
            consider(path, next.first, next.second, typed, typed_len, max_edits, false, false, steps, count, kChildPaths);
        }
        for (int i = 0; i < count; i++) {
            Path child = path;
            child.assumed = false;
            child.rest = 0;
            if (!extend(child, steps[i].id, path.score + steps[i].score, steps[i].edits)) continue;
            if (g_tokens[(size_t) steps[i].id].flags & kTail) keep_found(found, child, child.score - kEditPenalty * (float) steps[i].edits, steps[i].edits, 0);
            else push(queue, child, typed_len);
        }
    }
    // A correction is about to win and the search has not come across the typed letters as a
    // word of their own. Ask the model about exactly that word, so that the caller can tell a
    // rare word ("stork") from a typing error: the search alone may run out of time first.
    const std::u32string typed_word(typed, (size_t) typed_len);
    bool typed_found = false;
    const Found *best_found = nullptr;
    for (const Found &entry : found) {
        if (entry.key == typed_word) typed_found = true;
        if (!best_found || entry.candidate.score > best_found->candidate.score) best_found = &entry;
    }
    if (intact && max_edits > 0 && !typed_found && best_found && best_found->candidate.edits > 0 && !g_cancel.load()) {
        std::map<std::string, float> &typed_scores = g_checkpoints[base].typed_scores;
        const std::string text = (root_space ? " " : "") + prefix;
        Path path;
        auto known = typed_scores.find(text);
        llama_token word_tokens[kMaxPathTokens];
        const int k = llama_tokenize(g_vocab, text.data(), (int32_t) text.size(), word_tokens, kMaxPathTokens, false, false);
        bool usable = k > 0;
        for (int i = 0; usable && i < k; i++) {
            const uint8_t flags = g_tokens[(size_t) word_tokens[i]].flags;
            usable = (flags & kWord) && !(flags & kTail) && (i == 0 ? ((flags & kSpace) != 0) == root_space : !(flags & kSpace))
                    && extend(path, word_tokens[i], 0, 0);
        }
        if (usable && known != typed_scores.end()) {
            keep_found(found, path, known->second, 0, 0);
        } else if (usable && (decoded_count == 0 || restore(base))) {
            decoded_count = 0;
            float score = base_scores[(size_t) word_tokens[0]];
            bool complete_word = true;
            for (int i = 0; i < k; i++) {
                const float *logits = feed(word_tokens + i, 1, n + i);
                if (!logits) {
                    complete_word = false;
                    if (restore(base)) decoded_count = 0;
                    else intact = false;
                    break;
                }
                decoded[i] = word_tokens[i];
                decoded_count = i + 1;
                const float normalizer = log_sum_exp(logits);
                if (i + 1 < k) {
                    score += logits[word_tokens[i + 1]] - normalizer;
                } else {
                    double ending = 0;
                    for (llama_token id : g_end_tokens) ending += std::exp((double) (logits[id] - normalizer));
                    score = ending >= kMinEndProbability ? score + (float) std::log(ending) : -INFINITY;
                }
            }
            if (complete_word) {
                typed_scores[text] = score;
                keep_found(found, path, score, 0, 0);
            }
        }
    }
    g_searching.store(false);
    // Leave the model as it was after the prompt, ready for the next letter of the same word.
    if (!intact) forget();
    else if (decoded_count > 0) restore(base);

    std::sort(found.begin(), found.end(), [](const Found &a, const Found &b) { return a.candidate.score > b.candidate.score; });
    const std::u32string &typed_key = typed_word;
    bool typed_listed = typed_len == 0;
    std::vector<char32_t> letters;
    int likely = 0, extras = 0, phrases = 0;
    for (const Found &entry : found) {
        const float below = found.front().candidate.score - entry.candidate.score;
        const char32_t letter = next_letter(entry.key, typed_len);
        const bool on_new_key = letter != 0 && std::find(letters.begin(), letters.end(), letter) == letters.end();
        if (below <= kScoreWindow && likely < limit) {
            likely++;
        } else if (below <= kWideWindow && extras < kExtraWords && on_new_key && entry.log_end >= (float) std::log(kSureExtra)) {
            extras++;
        } else {
            continue;
        }
        if (letter != 0) letters.push_back(letter);
        // The word together with the next one, if the model is sure enough of it and that next
        // token is known to be a whole word.
        const auto seen = memo.find(entry.tokens);
        if (phrases < kMaxPhrases && entry.candidate.edits == 0 && seen != memo.end() && seen->second.follow >= 0
                && seen->second.follow_score >= (float) std::log(kPhraseProbability) && g_word_end.count({seen->second.follow})) {
            Path second;
            if (extend(second, seen->second.follow, 0, 0) && !second.text.empty()) {
                result.push_back(Candidate{entry.candidate.word + " " + second.text, entry.candidate.score + seen->second.follow_score, 0});
                phrases++;
            }
        }
        result.push_back(entry.candidate);
        if (entry.key == typed_key) typed_listed = true;
    }
    // "Can you" makes "Canyou", the same two words run together, pointless.
    std::vector<std::string> glued;
    for (const Candidate &candidate : result) {
        const size_t space = candidate.word.find(' ');
        if (space != std::string::npos) glued.push_back(candidate.word.substr(0, space) + candidate.word.substr(space + 1));
    }
    result.erase(std::remove_if(result.begin(), result.end(), [&](const Candidate &candidate) {
        return std::find(glued.begin(), glued.end(), candidate.word) != glued.end();
    }), result.end());
    // The typed letters as a word of their own are always reported when the model knows such a
    // word, however unlikely here: the caller needs it to tell a rare word from a typing error.
    for (const Found &entry : found) {
        if (!typed_listed && entry.key == typed_key) result.push_back(entry.candidate);
    }
    if (stats) {
        stats->expansions = expansions;
        stats->search_ms = now_ms() - searching;
    }
    return result;
}

std::vector<std::string> phrases(const std::string &context, const std::string &language,
                                 const std::string &prefix, int count, int max_words, int budget_ms) {
    std::vector<std::string> result;
    g_phrase_cancel.store(false);
    const double deadline = now_ms() + budget_ms;
    // The words to begin with. A quarter of the time at most: the rest is for continuing them.
    const std::vector<Candidate> starts = complete(context, language, prefix, 0, count + 2, budget_ms / 4, nullptr);
    std::lock_guard<std::mutex> lock(g_mutex);
    if (!g_ctx || g_phrase_cancel.load()) return result;

    if (g_pause_tokens.empty()) {
        for (llama_token id = 0; id < g_vocab_size; id++) {
            const std::string piece = token_piece(id);
            if (!piece.empty() && std::strchr(".,?!;:", piece[0])) g_pause_tokens.push_back(id);
        }
    }
    // "message", not "text" as in complete(): measured on a dozen beginnings, the model then
    // writes less about texts ("the text of the following") and more what one would send. It
    // costs reading the prompt a second time.
    std::string prompt = language + " message:\n" + context;
    size_t end = prompt.size();
    while (end > 0 && (prompt[end - 1] == ' ' || prompt[end - 1] == '\t')) end--;
    const bool root_space = end < prompt.size();
    prompt.resize(end);
    std::vector<llama_token> tokens((size_t) kMaxPromptTokens);
    const int n = llama_tokenize(g_vocab, prompt.data(), (int32_t) prompt.size(), tokens.data(), kMaxPromptTokens, true, false);
    if (n <= 0) return result;
    tokens.resize((size_t) n);

    g_searching.store(true);
    for (const Candidate &start : starts) {
        if ((int) result.size() >= count || g_phrase_cancel.load() || now_ms() >= deadline) break;
        // Not the two-word predictions: the word they begin with is in the list as well.
        if (start.edits != 0 || start.word.empty() || start.word.find(' ') != std::string::npos) continue;
        const std::string lead = (root_space ? " " : "") + start.word;
        llama_token first[kMaxPathTokens * 2];
        const int k = llama_tokenize(g_vocab, lead.data(), (int32_t) lead.size(), first, kMaxPathTokens * 2, false, false);
        if (k <= 0 || n + k + kMaxPhraseTokens >= kContextSize) continue;
        if (!read_prompt(tokens, nullptr)) break;
        g_current = -1;  // from here on the model has read more than the prompt
        const float *logits = feed(first, k, n);
        int position = n + k;
        std::string text = start.word;
        std::string word;  // the word being added; joins `text` once it is known to be whole
        int words = 1;
        size_t pause = 0;       // length of `text` at the last place it could well stop
        size_t weak_pause = 0;  // and at the place it could stop best, if there is no such
        double weak = kPhraseWeakPause;
        bool finished = false;  // the sentence came to its end
        for (int step = 0; logits && step < kMaxPhraseTokens; step++) {
            llama_token best = 0;
            for (llama_token id = 1; id < g_vocab_size; id++) if (logits[id] > logits[best]) best = id;
            const std::string piece = token_piece(best);
            const bool over = llama_vocab_is_eog(g_vocab, best) || llama_vocab_is_control(g_vocab, best)
                    || piece.empty() || piece.find('\n') != std::string::npos;
            if (over || piece[0] == ' ' || std::strchr(".,?!;:", piece[0])) {
                // What came before is whole now.
                text += word;
                word.clear();
                if (over) { finished = true; break; }
                if (words > 1) {
                    const float normalizer = log_sum_exp(logits);
                    double stop = 0;
                    for (llama_token id : g_pause_tokens) stop += std::exp((double) (logits[id] - normalizer));
                    if (stop >= kPhrasePause) pause = text.size();
                    if (stop >= weak) { weak = stop; weak_pause = text.size(); }
                }
                if (piece[0] == ' ') {
                    if (words >= max_words || text.size() >= kPhraseLength) break;
                    words++;
                }
            }
            word += piece;
            const char last = piece[piece.size() - 1];
            if (last == '.' || last == '?' || last == '!') {
                text += word;
                word.clear();
                finished = true;
                break;
            }
            if (g_phrase_cancel.load() || now_ms() >= deadline) break;
            logits = feed(&best, 1, position++);
        }
        if (!finished && (pause > 0 || weak_pause > 0)) text.resize(pause > 0 ? pause : weak_pause);
        while (!text.empty() && (text.back() == ',' || text.back() == ';' || text.back() == ':' || text.back() == ' ')) text.pop_back();
        // One word alone is what the keys offer already.
        if (text.find(' ') != std::string::npos && std::find(result.begin(), result.end(), text) == result.end()) result.push_back(text);
    }
    g_searching.store(false);
    // The model is left somewhere inside a phrase: the next call restores its snapshot of the prompt.
    g_current = -1;
    return result;
}

}  // namespace bbllama

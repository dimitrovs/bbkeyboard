// Word prediction with a language model run by llama.cpp. Not part of the original app.
#pragma once

#include <cstdint>
#include <string>
#include <vector>

namespace bbllama {

struct Candidate {
    std::string word;  // as the model writes it (case and accents included)
    float score;       // natural log of its probability
};

struct Stats {
    int context_tokens = 0;   // tokens in the prompt
    int decoded_tokens = 0;   // of those, tokens the model had to evaluate for this call (0: no run)
    double context_ms = 0;    // running the model
    double filter_ms = 0;     // picking the words from its answer
    int branches = 0;         // second tokens tried in one batch (swipe), or tokens added for long typed words
    double branch_ms = 0;     // running the model for those
};

// Loads a GGUF model, to run on the CPU. Replaces a model loaded earlier. Returns false and fills
// `error` on failure.
bool load(const std::string &path, int threads, std::string &error);
void unload();
bool is_loaded();

// The words most likely to follow `context` that begin with the letters in `prefix` (which may be
// empty: the next word). `context` is the text before the word, `language` its language in English
// ("English", "German"). Only words that begin with exactly those letters (case and accents
// aside) and are longer are found: there is no correction of typing errors. Best first: `limit`
// words, and a few more that go on with other letters (see kExtraWords). The model runs once
// per `context`; calls with the same context and a longer prefix reuse that run.
std::vector<Candidate> complete(const std::string &context, const std::string &language,
                                const std::string &prefix, int limit, Stats *stats);

// Where the letter keys are, for swipe(): each key's letter and centre, in the coordinates the
// touch points come in, and the width of a key. Keys without a letter are ignored.
struct KeyPosition {
    char32_t letter;
    float x;
    float y;
};
void set_keys(const std::vector<KeyPosition> &keys, float key_width);

// The words a swipe over the keys most likely means, best first, at most `limit`: words whose keys
// the swipe passes, weighed by how likely the model finds them after `context` (the same one run
// of the model as complete() for that context). `xs`, `ys` are the touch points in order.
// `finished`: the finger has left the screen. Words of two tokens are looked for only then, since
// that takes another run of the model, and the keyboard asks again and again while the finger
// moves. `ts`: when each point was touched, in milliseconds (may be empty).
std::vector<Candidate> swipe(const std::string &context, const std::string &language, const std::vector<float> &xs,
                             const std::vector<float> &ys, const std::vector<float> &ts, bool finished, int limit, Stats *stats);
// Loads the swipe network (OpenSwipe's swipe-model.bin, see swipe_net.h), which swipe() then uses in
// place of matching the shape alone. False if the file is missing or not such a network.
bool load_swipe_model(const std::string &path);
bool load_swipe_model(const std::vector<uint8_t> &bytes);  // the file's contents

}  // namespace bbllama

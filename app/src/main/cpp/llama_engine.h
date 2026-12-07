// Word prediction with a language model run by llama.cpp. Not part of the original app.
#pragma once

#include <string>
#include <vector>

namespace bbllama {

struct Candidate {
    std::string word;  // as the model writes it (case and accents included)
    float score;       // natural log of its probability, minus a penalty per edit
    int edits;         // typing errors assumed in the typed letters: 0 or 1
};

struct Stats {
    int context_tokens = 0;   // tokens in the prompt
    int decoded_tokens = 0;   // of those, tokens the model had to evaluate for this call
    int expansions = 0;       // partial words the model was asked to continue
    double context_ms = 0;
    double search_ms = 0;
};

// Loads a GGUF model. Replaces a model loaded earlier. Returns false and fills `error` on failure.
// With `accelerate` the model is run on a graphics or neural processor, which this build of the
// library must have a llama.cpp back end for and the device must offer: loading fails otherwise.
bool load(const std::string &path, int threads, bool accelerate, std::string &error);
// What runs the loaded model besides the CPU: the processor's name, or empty for the CPU alone.
std::string device();
void unload();
bool is_loaded();

// Makes a search that is running return early with what it has found so far.
void cancel();

// The words most likely to follow `context` that begin with the letters in `prefix` (which may be
// empty: the next word). `context` is the text before the word, `language` its language in English
// ("English", "German"). With max_edits 1, words one typing error away from the prefix are
// included. Best first, at most `limit`.
std::vector<Candidate> complete(const std::string &context, const std::string &language,
                                const std::string &prefix, int max_edits, int limit, int budget_ms,
                                Stats *stats);

// Up to `count` ways the text may go on after `context`, each a few words long and each beginning
// with a different word (one that starts with the letters in `prefix`, if there are any). The
// likeliest first words are found as by complete(); each is then continued with what the model
// finds most likely, up to `max_words` words or the end of the sentence.
std::vector<std::string> phrases(const std::string &context, const std::string &language,
                                 const std::string &prefix, int count, int max_words, int budget_ms);

}  // namespace bbllama

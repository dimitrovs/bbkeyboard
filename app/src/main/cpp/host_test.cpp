// Command-line harness for the prediction engine; not part of the app.
//   bbllama_host_test model.gguf [threads]   then lines of:
//     language|context|prefix          words that begin with the typed letters
//     language|context|@x,y x,y ...    words a swipe through those touch points means
//     keys|width|a x y|b x y|...       where the letter keys are (needed before a swipe)
// The context ends with the space typed before the word, as the keyboard passes it.
#include <cstdio>
#include <cstdlib>
#include <iostream>
#include <sstream>
#include <string>
#include <vector>

#include "llama_engine.h"

namespace {

std::vector<std::string> split(const std::string &line, char separator) {
    std::vector<std::string> parts;
    std::string part;
    std::istringstream in(line);
    while (std::getline(in, part, separator)) parts.push_back(part);
    return parts;
}

}  // namespace

int main(int argc, char **argv) {
    if (argc < 2) {
        fprintf(stderr, "usage: %s model.gguf [threads]\n", argv[0]);
        return 2;
    }
    std::string error;
    if (!bbllama::load(argv[1], argc > 2 ? atoi(argv[2]) : 4, error)) {
        fprintf(stderr, "load failed: %s\n", error.c_str());
        return 1;
    }
    std::string line;
    while (std::getline(std::cin, line)) {
        const std::vector<std::string> parts = split(line, '|');
        if (parts.size() >= 2 && parts[0] == "keys") {
            std::vector<bbllama::KeyPosition> keys;
            for (size_t i = 2; i < parts.size(); i++) {
                char letter = 0;
                float x = 0, y = 0;
                if (sscanf(parts[i].c_str(), " %c %f %f", &letter, &x, &y) == 3) keys.push_back(bbllama::KeyPosition{(char32_t) letter, x, y});
            }
            bbllama::set_keys(keys, (float) atof(parts[1].c_str()));
            continue;
        }
        if (parts.size() < 2) continue;
        const std::string &language = parts[0], &context = parts[1];
        const std::string prefix = parts.size() > 2 ? parts[2] : "";
        bbllama::Stats stats;
        std::vector<bbllama::Candidate> words;
        if (!prefix.empty() && prefix[0] == '@') {
            std::vector<float> xs, ys;
            for (const std::string &point : split(prefix.substr(1), ' ')) {
                float x = 0, y = 0;
                if (sscanf(point.c_str(), "%f,%f", &x, &y) == 2) { xs.push_back(x); ys.push_back(y); }
            }
            words = bbllama::swipe(context, language, xs, ys, 5, &stats);
            printf("[%s] + swipe of %zu points", context.c_str(), xs.size());
        } else {
            words = bbllama::complete(context, language, prefix, 8, &stats);
            printf("[%s] + \"%s\"", context.c_str(), prefix.c_str());
        }
        printf("  (%d tokens, %d run through the model in %.1f ms; words picked in %.1f ms)\n   ", stats.context_tokens,
               stats.decoded_tokens, stats.context_ms, stats.filter_ms);
        for (const auto &word : words) printf(" %s(%.1f)", word.word.c_str(), word.score);
        printf("\n");
    }
    bbllama::unload();
    return 0;
}

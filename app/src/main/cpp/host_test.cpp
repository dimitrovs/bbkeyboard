// Command-line harness for the prediction engine; not part of the app.
//   bbllama_host_test model.gguf [threads [budget_ms [gpu]]]   then lines of:  language|context|prefix|edits
#include <cstdio>
#include <cstdlib>
#include <iostream>
#include <string>

#include "llama_engine.h"

int main(int argc, char **argv) {
    if (argc < 2) {
        fprintf(stderr, "usage: %s model.gguf [threads [budget_ms [gpu]]]\n", argv[0]);
        return 2;
    }
    std::string error;
    if (!bbllama::load(argv[1], argc > 2 ? atoi(argv[2]) : 4, argc > 4, error)) {
        fprintf(stderr, "load failed: %s\n", error.c_str());
        return 1;
    }
    fprintf(stderr, "running on: %s\n", bbllama::device().empty() ? "CPU" : bbllama::device().c_str());
    std::string line;
    while (std::getline(std::cin, line)) {
        const size_t a = line.find('|');
        const size_t b = a == std::string::npos ? a : line.find('|', a + 1);
        const size_t c = b == std::string::npos ? b : line.find('|', b + 1);
        if (c == std::string::npos) continue;
        if (line.compare(c + 1, std::string::npos, "phrases") == 0) {
            // language|context|prefix|phrases  lists whole phrases instead of words
            printf("[%s] + \"%s\"  phrases:\n   ", line.substr(a + 1, b - a - 1).c_str(), line.substr(b + 1, c - b - 1).c_str());
            for (const auto &phrase : bbllama::phrases(line.substr(a + 1, b - a - 1), line.substr(0, a), line.substr(b + 1, c - b - 1), 4, 5, argc > 3 ? atoi(argv[3]) * 6 : 1500)) {
                printf(" {%s}", phrase.c_str());
            }
            printf("\n");
            continue;
        }
        bbllama::Stats stats;
        const auto words = bbllama::complete(line.substr(a + 1, b - a - 1), line.substr(0, a), line.substr(b + 1, c - b - 1),
                                             atoi(line.c_str() + c + 1), 8, argc > 3 ? atoi(argv[3]) : 240, &stats);
        printf("[%s] + \"%s\"  (%d tokens, %d read in %.0f ms; %d steps in %.0f ms)\n   ", line.substr(a + 1, b - a - 1).c_str(),
               line.substr(b + 1, c - b - 1).c_str(), stats.context_tokens, stats.decoded_tokens, stats.context_ms, stats.expansions, stats.search_ms);
        for (const auto &word : words) printf(" %s(%.1f%s)", word.word.c_str(), word.score, word.edits ? "*" : "");
        printf("\n");
    }
    bbllama::unload();
    return 0;
}

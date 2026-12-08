// Command-line harness for the prediction engine; not part of the app.
//   bbllama_host_test model.gguf [threads]   then lines of:  language|context|prefix
// The context ends with the space typed before the word, as the keyboard passes it.
#include <cstdio>
#include <cstdlib>
#include <iostream>
#include <string>

#include "llama_engine.h"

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
        const size_t a = line.find('|');
        const size_t b = a == std::string::npos ? a : line.find('|', a + 1);
        if (b == std::string::npos) continue;
        // Anything after a third '|' is ignored.
        const size_t c = line.find('|', b + 1);
        const std::string context = line.substr(a + 1, b - a - 1);
        const std::string prefix = line.substr(b + 1, c == std::string::npos ? std::string::npos : c - b - 1);
        bbllama::Stats stats;
        const auto words = bbllama::complete(context, line.substr(0, a), prefix, 8, &stats);
        printf("[%s] + \"%s\"  (%d tokens, %d run through the model in %.1f ms; words picked in %.1f ms)\n   ", context.c_str(), prefix.c_str(),
               stats.context_tokens, stats.decoded_tokens, stats.context_ms, stats.filter_ms);
        for (const auto &word : words) printf(" %s(%.1f)", word.word.c_str(), word.score);
        printf("\n");
    }
    bbllama::unload();
    return 0;
}

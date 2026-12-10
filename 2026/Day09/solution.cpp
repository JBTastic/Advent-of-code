#include <print>
#include <cassert>
#include <fstream>
#include <sstream>
#include <string>

using namespace std;

#define ASSERT(condition, ...) \
    if (!(condition)) { \
        std::println(__VA_ARGS__); \
        std::abort(); \
    }

string readFile(const string& filename) {
    ifstream file(filename);
    stringstream buffer;

    buffer << file.rdbuf();

    return buffer.str();
}

int part1(const string& input) {
    return -1;
}

int main() {
    string example1 = readFile("example1.txt");
    string example2 = readFile("example2.txt");
    string example3 = readFile("example3.txt");
    string input = readFile("input.txt");

    // Part 1
    int result1 = part1(example1);
    int expected1 = 290521;
    int result2 = part1(example2);
    int expected2 = 50104;
    int result3 = part1(example3);
    int expected3 = 1853455;

    ASSERT(result1 == expected1, "Expected {}, but got {}", expected1, result1);
    ASSERT(result2 == expected2, "Expected {}, but got {}", expected2, result2);
    ASSERT(result3 == expected3, "Expected {}, but got {}", expected3, result3);

    // println("{}", part1(input));

    return 0;
}

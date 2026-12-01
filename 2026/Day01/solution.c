#include <stdio.h>
#include <stdlib.h>

int part1(FILE *fptr) {
    // 5 Because max number of digits is 3, then \n and \0
    char line[5] = {0};

    // Array to store the count of numbers from 0 to 2010 (worst case)
    int numbers[2010] = {0};

    // Array to store the top 3 numbers
    int top3[3] = {0};

    // Read the content line by line
    while (fgets(line, sizeof(line), fptr)) {
        int number = atoi(line);
        numbers[number]++;
    }

    // Get top 3 numbers in O(n)
    for (int i = 0; i < 2010; i++) {
        if (numbers[i] == 0) {
            continue;
        }
        if (numbers[i] > numbers[top3[0]]) {
            top3[2] = top3[1];
            top3[1] = top3[0];
            top3[0] = i;
        } else if (numbers[i] > numbers[top3[1]]) {
            top3[2] = top3[1];
            top3[1] = i;
        } else if (numbers[i] > numbers[top3[2]]) {
            top3[2] = i;
        }
    }

    // Return result
    return top3[0] * top3[1] * top3[2];
}

int part2(FILE *fptr) {
    // 5 Because max number of digits is 3, then \n and \0
    char line[5] = {0};

    // Array to store the count of numbers from 0 to 2010 (worst case)
    int numbers[2010] = {0};

    // Array to store the worst 3 numbers
    int worst3[3] = {0}; // Initialize with a large number

    // Read the content line by line
    while (fgets(line, sizeof(line), fptr)) {
        int number = atoi(line);
        numbers[number]++;
    }

    // Get worst 3 numbers in O(n)
    for (int i = 0; i < 2010; i++) {
        if (numbers[i] == 0) {
            continue;
        }
        if (numbers[i] < numbers[worst3[0]] || worst3[0] == 0) {
            worst3[2] = worst3[1];
            worst3[1] = worst3[0];
            worst3[0] = i;
        } else if (numbers[i] < numbers[worst3[1]]) {
            worst3[2] = worst3[1];
            worst3[1] = i;
        } else if (numbers[i] < numbers[worst3[2]]) {
            worst3[2] = i;
        }
    }

    // Return result
    return worst3[0] * worst3[1] * worst3[2];
}

int main() {
    // Open the file in read mode
    FILE *exPtr = fopen("example.txt", "r");
    FILE *inPtr = fopen("input.txt", "r");

    if (!exPtr || !inPtr) {
        fprintf(stderr, "Error opening files\n");
        return 1;
    }

    int result1 = part1(inPtr);
    printf("Part 1: %d\n", result1);

    rewind(exPtr);
    rewind(inPtr);

    int result2 = part2(inPtr);
    printf("Part 2: %d\n", result2);

    fclose(exPtr);
    fclose(inPtr);
}
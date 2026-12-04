import java.io.File

fun main() {
    val example = File("example.txt").readText()
    val input = File("input.txt").readText()
    val exampleLines = File("example.txt").readLines()

    // Part 1
    // Test each line of example
    val actual: List<Int> = exampleLines.map { part1(it) }
    val expected = listOf(3, 2, 5, 4, 1, 1)
    actual.indices.forEach {
        assert(actual[it] == expected[it]) { "Expected: ${expected[it]}, but got: ${actual[it]}" }
    }
    // Test whole example
    val expectedSum = part1(example)
    assert(expectedSum == 16) { "Expected: 16, but got: $expectedSum" }

    // Real input
    println("Part1: ${part1(input)}")

    // Part 2
    // Real input
    val input2 = input.replace("\n", "")
    println("Part2: ${part1(input2)}")
}

fun part1(content: String): Int {
    val lines: List<String> = content.split("\n")
    var result = 0

    for (i in lines.indices) {
        var line = lines[i]

        // If whole line is only '?', shortest sequence is 1
        if (line.all { it == '?' }) {
            result++
            continue
        }

        // Drop all '?' from the beginning and end of the string
        var chars: MutableList<Char> = line.toMutableList()
        while (chars.firstOrNull() == '?') {
            chars.removeAt(0)
        }
        while (chars.lastOrNull() == '?') {
            chars.removeAt(chars.lastIndex)
        }

        // Only one character, shortest sequence is 1
        if (chars.size == 1) {
            result++
            continue
        }

        // Check the smallest possible period by building a sequence from the known chars.
        // If a character conflicts with the sequence, increase the period and try again
        // until a valid period is found. That period is the length of the shortest sequence.
        var period = 1
        var found = false
        while (!found && period < chars.size) {
            val sequence = MutableList(period) { '?' }
            var valid = true

            for (j in chars.indices) {
                val patternIndex = j % period

                if (chars[j] == '?') continue

                if (sequence[patternIndex] == '?') {
                    sequence[patternIndex] = chars[j]
                } else if (sequence[patternIndex] != chars[j]) {
                    valid = false
                    break
                }
            }

            if (valid) {
                found = true
            } else {
                period++
            }
        }

        result += period
    }

    return result
}

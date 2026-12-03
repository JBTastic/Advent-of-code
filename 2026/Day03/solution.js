import assert from "node:assert/strict";

if (import.meta.main) {
    main();
}

async function main() {
    const content = await Bun.file("input.txt").text();

    const ex1 = `#...#
.....
.....
.....
#...#`;
    const ex2 = `.#..#
.....
.....
.#..#
.....`;
    const ex3 = `#.###
.##.#
##.##
.#.#.
.##.#`;
    const ex4 = `#...#..
.......
..#...#
.......
#...#..
.......
..#...#`;
    const ex5 = `#.#.#
.....
#.#.#
.....
#.#.#`;
    const ex6 = `#####
#####
#####
#####
#####`;

    assert.strictEqual(part1(ex1), 1);
    assert.strictEqual(part1(ex2), 1);
    assert.strictEqual(part1(ex3), 1);
    assert.strictEqual(part1(ex4), 2);
    assert.strictEqual(part1(ex5), 5);
    assert.strictEqual(part1(ex6), 30);

    console.log(`Part 1: ${part1(content)}`);
}

function part1(content) {
    const lines = content.split("\n");
    const charArrays = lines.map(line => [...line]);
    let result = 0;

    for (let top = 0; top < charArrays.length - 1; top++) {
        for (let left = 0; left < charArrays[0].length; left++) {
            if (charArrays[top][left] === ".") {
                continue;
            }
            
            for (let right = left + 1; right < charArrays[0].length; right++) {
                if (charArrays[top][right] === ".") {
                    continue;
                }
                
                // Calculate bottom because it has to be a square
                let bottom = top + (right - left);

                if (bottom >= charArrays.length) {
                    break;
                }

                if (charArrays[bottom][left] === "#" && charArrays[bottom][right] === "#") {
                    result++;
                }
            
            }
            charArrays[top][left] = "."; // Got all possible squares with this top left corner
        }
    }
    return result;
}
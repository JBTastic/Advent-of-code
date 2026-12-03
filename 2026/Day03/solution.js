import assert from "node:assert/strict";
import { examples } from "./examples.js";

if (import.meta.main) {
    main();
}

async function main() {
    const content = await Bun.file("input.txt").text();

    // Part 1
    assert.strictEqual(part1(examples[0][0]), 1);
    assert.strictEqual(part1(examples[0][1]), 1);
    assert.strictEqual(part1(examples[0][2]), 1);
    assert.strictEqual(part1(examples[0][3]), 2);
    assert.strictEqual(part1(examples[0][4]), 5);
    assert.strictEqual(part1(examples[0][5]), 30);

    console.log(`Part 1: ${part1(content)}`);

    // Part 2
    assert.strictEqual(part2(examples[1][0]), 1);
    assert.strictEqual(part2(examples[1][1]), 1);
    assert.strictEqual(part2(examples[1][2]), 1);
    assert.strictEqual(part2(examples[1][3]), 1);
    assert.strictEqual(part2(examples[1][4]), 6);
    assert.strictEqual(part2(examples[1][5]), 6);
    assert.strictEqual(part2(examples[1][6]), 5);
    assert.strictEqual(part2(examples[1][7]), 196);

    console.log(`Part 2: ${part2(content)}`);
}

function part1(content) {
    const lines = content.split("\n");
    const charArrays = lines.map(line => [...line]);
    let result = 0;

    for (let top = 0; top < charArrays.length - 1; top++) {
        for (let left = 0; left < charArrays[0].length - 1; left++) {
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

function isOutOfBounds(x, max) {
    return x < 0 || x >= max;
}

function part2(content) {
    // First get all the normal squares
    let result = part1(content);

    // Then only get the rotated squares
    const lines = content.split("\n");
    const charArrays = lines.map(line => [...line]);

    for (let top = 0; top < charArrays.length - 1; top++) {
        for (let mostLeft = 0; mostLeft < charArrays[0].length - 1; mostLeft++) {
            if (charArrays[top][mostLeft] === ".") {
                continue;
            }

            // Only search for "#" that are down, right from the current one
            for (let bottom = top + 1; bottom < charArrays.length; bottom ++) {
                for (let mostRight = mostLeft + 1; mostRight < charArrays[0].length; mostRight++) {
                    if (charArrays[bottom][mostRight] === ".") {
                        continue;
                    }

                    // Calculate the other two points, only downwards to avoid double-counting
                    let dx = bottom - top;
                    let dy = mostRight - mostLeft;

                    // Has to be inbounds
                    if (isOutOfBounds(top + dy, charArrays.length) ||
                        isOutOfBounds(bottom + dy, charArrays.length) ||
                        isOutOfBounds(mostLeft - dx, charArrays[0].length) ||
                        isOutOfBounds(mostRight - dx, charArrays[0].length)) {
                        break;
                    }

                    // If the other two calculated points are "#", it is a valid rotated square
                    if (charArrays[top+dy][mostLeft-dx] === "#" && charArrays[bottom+dy][mostRight-dx] === "#") {
                        result++;
                    }
                }
            }
            charArrays[top][mostLeft] = "."; // Got all possible squares with this top left corner
        }
    }

    return result;
}
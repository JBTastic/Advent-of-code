import assert from "node:assert/strict";

if (import.meta.main) {
    main();
}

async function main() {
    const input: string = await Bun.file("input.txt").text();
    const example: string = await Bun.file("example.txt").text();

    // Part 1
    assert.strictEqual(part1(example), 4268);
    console.log(`Part 1: ${part1(input)}`);
}

type Operation = (current: number) => number;

function part1(input: string): number {
    const buttons: string[] = input.split(" ");
    const operations: Operation[] = []
    
    // Parse the input and make each to a function
    for (const button of buttons) {
        operations.push(parse(button));
    }
    
    // Try each combination of 3 operations
    const results = new Set<number>();
    for (let i = 0; i < operations.length; i++) {
        for (let j = 0; j < operations.length; j++) {
            for (let k = 0; k < operations.length; k++) {
                let currentNumber: number = 0;
                currentNumber = operations[i](currentNumber);
                currentNumber = operations[j](currentNumber);
                currentNumber = operations[k](currentNumber);
                results.add(currentNumber);
            }
        }
    }

    // Sum all the unique results
    return [...results].reduce((a, b) => a + b, 0);
}

function parse(input: string): Operation {
    if (input.length === 3) {
        return (current: number) => append(current, parseInt(input[1]));
    }

    if (input.length === 4) {
        if (input[1] === "*"){
            return (current: number) => multiply(current, parseInt(input[2]));
        } else {
            return (current: number) => divide(current, parseInt(input[2]));
        }
    }

    if (input.length === 5) {
        return (current: number) => oct(current);
    }

    if (input[1] === "b") {
        return (current: number) => bksp(current);
    } 

    return (current: number) => replace(current, parseInt(input[1]), parseInt(input[4]));
}

function append(current: number, x: number): number {
    return (current * 10 + x);
}
function multiply(current: number, x: number): number {
    return current * x;
}
function divide(current: number, x: number): number {
    return Math.floor(current / x);
}
function replace(current: number, x: number, y:number): number {
    let newString: string = "";
    for (const char of current.toString()) {
        if (char === x.toString()) {
            newString += y.toString();
        } else {
            newString += char;
        }
    }
    return parseInt(newString);
}
function oct(current: number): number {
    return parseInt(current.toString(8));
}
function bksp(current: number): number {
    return ((current - (current % 10)) / 10);
}
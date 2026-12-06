# Advent of Code Solutions

[Advent of Code](https://adventofcode.com/) is an Advent calendar of small programming puzzles for a variety of skill levels that can be solved in any programming language you like. People use them as interview prep, company training, university coursework, practice problems, a speed contest, or to challenge each other. (Source: https://adventofcode.com/2025/about)

## About This Repository

This repository contains my personal solutions to the Advent of Code puzzles. The goal is to share my approach and thought process, not necessarily to provide the most efficient or optimal solutions. These solutions are primarily for educational purposes and for others to compare different methods of solving the puzzles.

I don't solve the puzzles with an AI agent. The ideas and the code are my own work. Sometimes I ask an LLM chatbot for help with a specific question, for example about a language feature or an algorithm, but not to write the solutions for me.

## Languages & Tools

| Year | Language                          | Solution file             |
| ---- | --------------------------------- | ------------------------- |
| 2024 | Python                            | `DayXX/dayX.py`           |
| 2025 | Python                            | `DayXX/solution.py`       |
| 2026 | A different language every day    | `DayXX/solution.<ext>`    |

In 2026, I'm challenging myself to use a different programming language for each day:

| Day | Language |
| --- | -------- |
| 01  | C        |
| 02  | Rust     |
| 03  | JavaScript (Bun) |
| 04  | Kotlin   |
| 05  | TypeScript (Bun) |
| 06  | C#       |

The solutions for each day are self-contained and can be run independently. Feel free to explore and adapt them for your own learning.

## Repository Structure (2025 and 2026)

```
2025/
└── Day01/
    ├── solution.py    # the solution
    ├── example.txt    # example input from the puzzle description
    └── input.txt      # your personal puzzle input (not included, see below)
2026/
└── Day01/
    ├── solution.c     # file extension depends on the language of the day
    ├── example.txt    # not every day has one, see below
    └── input.txt      # not included, see below
```

Some days have extra files, e.g. `Cargo.toml` and `Cargo.lock` for Rust, `examples.js` with the puzzle examples for JavaScript, or `package.json` and `tsconfig.json` for TypeScript.

## Running the Solutions

### 1. Get your puzzle input

Every Advent of Code user gets their own puzzle input, and the inputs are not meant to be shared publicly. That's why `input.txt` is **not** part of this repository (it is listed in `.gitignore`), so you have to add it yourself:

1. Log in on [adventofcode.com](https://adventofcode.com/).
2. Open the puzzle of the day, e.g. `https://adventofcode.com/2025/day/1`.
3. At the bottom of the puzzle page, click **"get your puzzle input"** (or open `https://adventofcode.com/2025/day/1/input` directly).
4. Save the content as `input.txt` in the folder of that day, e.g. `2025/Day01/input.txt`.

The solutions open `input.txt` with a relative path, so **you have to run them from inside the day's folder**, otherwise the file won't be found.

### 2a. Python (2025)

Requires Python 3.

```bash
# Navigate to the desired day's directory
cd 2025/Day01

# Run the solution
python solution.py   # or python3 solution.py if required
```

The answers for part 1 and part 2 are printed to the terminal.

### 2b. 2026 (a different language every day)

Check the table in [Languages & Tools](#languages--tools) to see which language a day uses, then follow the instructions for that language below. Always run the commands from inside the day's folder.

#### C

Used on: Day 01

Requires a C compiler such as `gcc` (or `clang`).

```bash
# Navigate to the desired day's directory
cd 2026/Day01

# Compile
gcc solution.c -o solution.out

# Run
./solution.out
```

Compiled binaries (`*.out`) are ignored by git.

#### Rust

Used on: Day 02

Requires the Rust toolchain with `cargo` (install it via [rustup](https://rustup.rs/)). The solutions use the 2024 edition, so Rust 1.85 or newer is needed.

```bash
# Navigate to the desired day's directory
cd 2026/Day02

# Compile and run
cargo run
```

`cargo` builds into the `target/` folder, which is ignored by git.

#### JavaScript (Bun)

Used on: Day 03

Requires [Bun](https://bun.sh/). The solutions use Bun-specific APIs (e.g. `Bun.file`), so they don't run with plain Node.js.

```bash
# Navigate to the desired day's directory
cd 2026/Day03

# Run
bun solution.js
```

There is no build step. If you use VS Code with the [Bun extension](https://marketplace.visualstudio.com/items?itemName=oven.bun-vscode), the launch configuration **"Bun: Debug current file"** in `.vscode/launch.json` runs and debugs the open file from its own folder.

#### Kotlin

Used on: Day 04

Requires the Kotlin compiler `kotlinc` (e.g. via [SDKMAN!](https://sdkman.io/): `sdk install kotlin`) and a Java runtime (JDK 17 or newer).

```bash
# Navigate to the desired day's directory
cd 2026/Day04

# Compile into a runnable jar (includes the Kotlin runtime)
kotlinc solution.kt -include-runtime -d solution.jar

# Run (-ea enables the example checks, see below)
java -ea -jar solution.jar
```

Compiling takes a few seconds. The `*.jar` files are ignored by git.

#### TypeScript (Bun)

Used on: Day 05

Requires [Bun](https://bun.sh/). Like the JavaScript solutions, they use Bun-specific APIs (e.g. `Bun.file`). Each day is a small Bun project with its own `package.json` and `tsconfig.json`.

```bash
# Navigate to the desired day's directory
cd 2026/Day05

# Install the dependencies (TypeScript and the Bun types), only needed once
bun install

# Type-check and run
bun run start
```

`bun run start` runs the `start` script from `package.json`, which first type-checks the code with `tsc --noEmit` and only runs the solution if there are no type errors. `bun solution.ts` would also work, but Bun doesn't check types on its own, it just strips them. The `node_modules/` folder is ignored by git.

#### C#

Used on: Day 06

Requires the [.NET SDK](https://dotnet.microsoft.com/download) 10 or newer. The solutions are single files without a project file (`.csproj`), and running a single `.cs` file directly with `dotnet run` is only supported since .NET 10.

```bash
# Navigate to the desired day's directory
cd 2026/Day06

# Compile and run
dotnet run solution.cs
```

The first run takes a few seconds because the file is compiled first. The build output is stored outside of the repository, so there is nothing to ignore in the day's folder.

## Running the Example Instead of Your Input

Most day folders contain an `example.txt` with the small example from the puzzle description. Running it is useful to check a solution against the expected result given in the puzzle text. You only have to change which file is passed to the parts. How exactly depends on the language:

### Python

Most solutions read both files at the bottom of `solution.py` and pass the data to `part1` and `part2`:

```python
if __name__ == "__main__":
    with open("example.txt", "r") as example:
        example_data = example.read()

    with open("input.txt", "r") as input:
        input_data = input.read()

    part1(input_data)   # change to part1(example_data)
    part2(input_data)   # change to part2(example_data)
```

Some solutions open the file inside `part1`/`part2` instead (e.g. `with open("input.txt", "r")`). There, just replace `"input.txt"` with `"example.txt"`.

### C

`main()` opens both files and passes a file pointer to each part:

```c
FILE *exPtr = fopen("example.txt", "r");
FILE *inPtr = fopen("input.txt", "r");

int result1 = part1(inPtr);   // change to part1(exPtr)
...
int result2 = part2(inPtr);   // change to part2(exPtr)
```

Recompile after the change (`gcc solution.c -o solution.out`) and run `./solution.out` again.

Note: The C solution currently opens both files, so `input.txt` has to exist even if you only want to run the example.

### Rust

The Rust solution doesn't use an `example.txt`. The examples from the puzzle description are written directly into `main()` and checked with `assert_eq!` against the expected results every time you run the solution:

```rust
let _example_data1 = vec!["obbvb", "roygbv", "vbgyor", "vvvvvv"];
assert_eq!(part1(&_example_data1[0]), 16);
```

If one of these checks fails, the program stops with an error before printing the result for your input. To try your own example, add another `assert_eq!` line, or print the result directly, e.g. `println!("{}", part1("roygbv"));`.

### JavaScript (Bun)

The examples are stored in `examples.js` next to the solution. `examples[0]` holds the examples for part 1, `examples[1]` the ones for part 2. `main()` in `solution.js` checks all of them with `assert.strictEqual` against the expected results before printing the results for your input:

```js
assert.strictEqual(part1(examples[0][0]), 1);
```

If one of these checks fails, the program stops with an `AssertionError`. To try your own example, add it to `examples.js` and add another `assert.strictEqual` line, or print the result directly, e.g. `console.log(part1(examples[0][0]));`.

### Kotlin

The Kotlin solutions read `example.txt` and check the results for the examples with `assert` before printing the results for your input:

```kotlin
val expected = listOf(3, 2, 5, 4, 1, 1)
...
assert(expectedSum == 16) { "Expected: 16, but got: $expectedSum" }
```

On the JVM, `assert` is **disabled by default**. The checks only run if you start the program with `java -ea -jar solution.jar`. Without `-ea`, a wrong result for the examples goes unnoticed. To run a part with the example instead of your input, change `part1(input)` to `part1(example)` in `main()` then compile and run it again.

### TypeScript (Bun)

`main()` in `solution.ts` reads `example.txt` and checks the results for the example with `assert.strictEqual` before printing the results for your input:

```ts
assert.strictEqual(part1(example), 4268);
console.log(`Part 1: ${part1(input)}`);
```

If a check fails, the program stops with an `AssertionError`. To run a part with the example instead of your input, change `part1(input)` to `part1(example)` and run `bun run start` again.

### C#

`main()` in `solution.cs` reads `example.txt` and checks the results for the example with `Debug.Assert` before printing the results for your input:

```csharp
int result = part1(example);
const int expected = 6;
Debug.Assert(result == expected, $"Expected {expected}, got {result}");
Console.WriteLine($"Part 1: {part1(input)}");
```

`Debug.Assert` only runs in a Debug build. `dotnet run` builds in Debug by default, so the checks are active. With `dotnet run -c Release solution.cs` they are skipped. If a check fails, the program stops with `Assertion failed.` and the message. To run a part with the example instead of your input, change `part1(input)` to `part1(example)` and run `dotnet run solution.cs` again.

Some parts get extra arguments besides the input. On Day 06, `part2` also takes the target light and three given coordinates, which are different for the example (see the `Debug.Assert` call for part 2 in `main()`), so change those as well.

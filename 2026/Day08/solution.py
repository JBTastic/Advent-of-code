def part1(data: str):
    lines = data.splitlines()
    seed = lines[0].split(" ")[1]
    start = int(lines[1].split(" ")[2])
    length = int(lines[2].split(" ")[2])
    final_pw_length = start + length

    extended_seed = seed
    i = 0
    while i < len(extended_seed) and len(extended_seed) < final_pw_length:
        extended_seed += extended_seed[i:i+i+1][::-1]
        i += 1

    return extended_seed[start-1:final_pw_length-1]

def part2(data: str):
    lines = data.splitlines()
    seed = lines[0].split(" ")[1]
    start = int(lines[1].split(" ")[2]) + 100000000000000
    length = int(lines[2].split(" ")[2])
    final_pw_length = start + length

    extended_seed = seed
    i = 0
    while i < len(extended_seed) and len(extended_seed) < final_pw_length:
        extended_seed += extended_seed[i:i+i+1][::-1]
        i += 1

    return extended_seed[start-1:final_pw_length-1]


if __name__ == "__main__":
    with open("example.txt", "r") as example:
        example_data = example.read()
        
    with open("input.txt", "r") as input:
        input_data = input.read()
        
    # Part 1
    expected = "dceacbed"
    actual = part1(example_data) 
    assert actual == expected, f"Expected {expected}, but got {actual}"
    print(part1(input_data))

    # Part 2
    expected2 = "edebcaac"
    actual2 = part2(example_data)
    assert actual2 == expected2, f"Expected {expected2}, but got {actual2}"
    print(part2(input_data))

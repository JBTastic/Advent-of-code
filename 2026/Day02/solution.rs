use std::fs;

fn main() {
    let _input_data = fs::read_to_string("input.txt").unwrap();
    let _example_data = vec!["obbvb", "roygbv", "vbgyor", "vvvvvv"];
    assert_eq!(part1(&_example_data[0]), 16);
    assert_eq!(part1(&_example_data[1]), 11);
    assert_eq!(part1(&_example_data[2]), 30);
    assert_eq!(part1(&_example_data[3]), 35);
    println!("Part 1: {}", part1(&_input_data));
}

// roygbv
// 012345
fn part1(input: &str) -> i32 {
    let mut cur = 0;
    let mut next = 0;
    let mut result = 0;

    for char in input.chars() {
        match char {
            'r' => next = 0,
            'o' => next = 1,
            'y' => next = 2,
            'g' => next = 3,
            'b' => next = 4,
            'v' => next = 5,
            _ => {}
        }
        if cur == next {
            result += 6
        } else if next < cur {
            result += 6 - (cur - next);
        } else {
            result += next - cur;
        }
        cur = next;
    }

    return result;
}

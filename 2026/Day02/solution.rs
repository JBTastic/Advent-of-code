use std::fs;

fn main() {
    let _input_data = fs::read_to_string("input.txt").unwrap();

    let _example_data1 = vec!["obbvb", "roygbv", "vbgyor", "vvvvvv"];
    assert_eq!(part1(&_example_data1[0]), 16);
    assert_eq!(part1(&_example_data1[1]), 11);
    assert_eq!(part1(&_example_data1[2]), 30);
    assert_eq!(part1(&_example_data1[3]), 35);
    println!("Part 1: {}", part1(&_input_data));

    let _example_data2 = vec!["rybryb", "vrvbvg", "groovyyoyo", "roygbvroygbvroygbv"];
    assert_eq!(part2(&_example_data2[0]), 32);
    assert_eq!(part2(&_example_data2[1]), 33);
    assert_eq!(part2(&_example_data2[2]), 55);
    assert_eq!(part2(&_example_data2[3]), 103);
    println!("Part 2: {}", part2(&_input_data));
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

// roygbv
fn part2(input: &str) -> i32 {
    let chars: [char; 6] = ['r', 'o', 'y', 'g', 'b', 'v'];
    let mut input_chars: Vec<char> = input.chars().collect();

    let mut looking_for: i32 = 0; // Index in chars array of character we are looking for to maximize score
    let mut result: i32 = 0; // Final score
    let mut score: i32 = 6; // The amount of points we get for finding the looking_for character

    // Do this until we have no more characters left in input_chars
    while input_chars.len() > 0 {
        // Find index of character we are looking for in input_chars
        let index: Option<usize> = input_chars
            .iter()
            .position(|&c| c == chars[looking_for as usize]);

        // Didn't find the character we are looking for, so search for
        // the next best character which will give us one less point.
        if index.is_none() {
            looking_for = (looking_for - 1).rem_euclid(6); // Only get numbers between 0 and 5
            score -= 1;
            continue;
        }

        // Found the character we are looking for, so remove it from input_chars
        // and add the score to result. Reset score to 6 and continue looking for the same character.
        input_chars.remove(index.unwrap());
        result += score;
        score = 6;
    }

    return result;
}

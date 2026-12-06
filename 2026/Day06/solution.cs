using System.Diagnostics;

main();

void main()
{
    string example = File.ReadAllText("example.txt");
    string input = File.ReadAllText("input.txt");

    // Part 1
    int result = part1(example);
    const int expected = 6;
    Debug.Assert(result == expected, $"Expected {expected}, got {result}");
    Console.WriteLine($"Part 1: {part1(input)}");
}

int part1(string input)
{
    List<string> lines = input.Split(Environment.NewLine).ToList();

    // Build a connections dictionary
    // Key: a number, Value: a set of numbers that are connected to the key
    Dictionary<int, HashSet<int>> connections = new();
    foreach (string line in lines)
    {
        // Number on the left
        int first = int.Parse(line.Split('-')[0]);

        // Numbers on the right as HashSet
        HashSet<int> second = line.Split('-')[1]
                               .Split(',')
                               .Select(int.Parse)
                               .ToHashSet();

        // Use first as key, and add second to the value set
        if (!connections.TryGetValue(first, out HashSet<int>? valueFirst))
        {
            valueFirst = new HashSet<int>();
            connections[first] = valueFirst;
        }
        valueFirst.UnionWith(second);

        // For each number in second, use it as key and add first to the value set
        foreach (int num in second)
        {

            if (!connections.TryGetValue(num, out HashSet<int>? valueSecond))
            {
                valueSecond = new HashSet<int>();
                connections[num] = valueSecond;
            }

            valueSecond.Add(first);
        }
    }

    // Remove all numbers which only have 3 or less connections
    // Since these numbers are on the edge of the graph
    // Do this until there is only 1 number left (the center of the graph)
    while (connections.Count > 1)
    {
        List<int> numbersToRemove = connections.Where(kvp => kvp.Value.Count <= 3).Select(kvp => kvp.Key).ToList();
        foreach (int numberToRemove in numbersToRemove)
        {
            connections.Remove(numberToRemove);
            connections.Values.ToList().ForEach(set => set.Remove(numberToRemove));
        }
    }

    return connections.Keys.First();
}
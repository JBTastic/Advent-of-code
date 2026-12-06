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

    // Part 2
    Point result2 = part2(example, 7, [new(11, 20), new(10, 22), new(12, 20)]);
    Point expected2 = new(12, 22);
    Debug.Assert(result2 == expected2, $"Expected {expected2}, got {result2}");
    Console.WriteLine($"Part 2: {part2(input, 2026, [new(47, 30), new(29, 59), new(56, 35)])}");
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

Point part2(string input, int target, Point[] givenPoints)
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

    // Build a complete coordinate system
    // Each number gets a Point
    Dictionary<int, Point> coordinates = new();
    foreach (int id in connections.Keys)
    {
        coordinates.Add(id, new Point(-1, -1));
    }

    int sideLength = (connections.Count(kvp => kvp.Value.Count == 3) / 4) + 2;

    // Get a random corner and use this as 0,0
    int originId = connections.First(x => x.Value.Count == 2).Key;
    coordinates[originId] = new Point(0, 0);

    // Go through the line from left to right
    int currentId = originId;
    List<int> currentLine = new() { currentId };
    for (int x = 0; x < sideLength - 1; x++)
    {
        int nextId = connections[currentId].First(x => coordinates[x] == new Point(-1, -1) && connections[x].Count <= 3);
        currentLine.Add(nextId);
        coordinates[nextId] = new Point(coordinates[currentId].X + 1, 0);
        currentId = nextId;
    }

    // Go through lines from top to bottom
    for (int y = 0; y < sideLength - 1; y++)
    {
        // Go through the line from left to right
        for (int x = 0; x < sideLength; x++)
        {
            // From the line above, for each number find the only number that has no coordinates yet
            // This number is guaranteed to be below it
            // Then add coordinates for this number below
            int nextId = connections[currentLine[x]].First(x => coordinates[x] == new Point(-1, -1));
            coordinates[nextId] = new Point(coordinates[currentLine[x]].X, coordinates[currentLine[x]].Y + 1);
            currentLine[x] = nextId;
        }
    }

    Point ownA = coordinates[2] - coordinates[1];
    Point ownB = coordinates[3] - coordinates[1];
    Point givenA = givenPoints[1] - givenPoints[0];
    Point givenB = givenPoints[2] - givenPoints[0];

    Func<Point, Point>[] transformations = [identity, rotate90, rotate180, rotate270, mirrorHorizontal, mirrorVertical, mirrorDiagonal, mirrorAntiDiagonal];

    foreach (Func<Point, Point> transformation in transformations)
    {
        Point transformedOwnA = transformation(ownA);
        Point transformedOwnB = transformation(ownB);

        if (transformedOwnA == givenA && transformedOwnB == givenB)
        {
            // The orientation is correct, so we can calculate the coordinates of the target number
            // Shift the grid so that light 1 lands on its given coordinates
            Point offset = givenPoints[0] - transformation(coordinates[1]);
            return transformation(coordinates[target]) + offset;
        }
    }

    // Something went wrong, return an invalid point
    return new Point(-1, -1);
}

// The 8 orientations of a square (4 rotations, each with or without mirroring)
// Rotations are clockwise

// No change
Point identity(Point p) => new(p.X, p.Y);

// Rotate 90° clockwise
Point rotate90(Point p) => new(-p.Y, p.X);

// Rotate 180°
Point rotate180(Point p) => new(-p.X, -p.Y);

// Rotate 270° clockwise (= 90° counterclockwise)
Point rotate270(Point p) => new(p.Y, -p.X);

// Mirror left <-> right
Point mirrorHorizontal(Point p) => new(-p.X, p.Y);

// Mirror top <-> bottom
Point mirrorVertical(Point p) => new(p.X, -p.Y);

// Mirror along the diagonal from top left to bottom right
Point mirrorDiagonal(Point p) => new(p.Y, p.X);

// Mirror along the diagonal from top right to bottom left
Point mirrorAntiDiagonal(Point p) => new(-p.Y, -p.X);

record struct Point(int X, int Y)
{
    public static Point operator +(Point a, Point b) => new(a.X + b.X, a.Y + b.Y);
    public static Point operator -(Point a, Point b) => new(a.X - b.X, a.Y - b.Y);
}
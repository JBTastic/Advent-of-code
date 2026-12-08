import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.io.IOException;
import java.util.Map;

void main() {
    String example = "";
    String input = "";
    try {
        example = Files.readString(Path.of("example.txt"));
        input = Files.readString(Path.of("input.txt"));
    } catch (IOException e) {
        System.err.println("Error reading files: " + e.getMessage());
    }

    // Part 1
    Point actual = part1(example, "SHOVEL");
    Point expected = new Point(10185, 13797);
    assert actual.equals(expected) : "Part 1 failed: Expected " + expected + ", got " + actual;
    System.out.println("Part 1: " + part1(input, "SHOVEL"));
}

Point part1(String input, String start) {
    Map<String, Data> map = new HashMap<>();
    List<String> lines = input.lines().toList();

    // Parse the input string and put it in HashMaps
    for (String line : lines) {
        String[] parts = line.strip().split("\\s+");
        String name = parts[0];
        if (parts[2].equals("at")) { // At
            String[] currentCoordinate = parts[3].split(",");
            int x = Integer.parseInt(currentCoordinate[0]);
            int y = Integer.parseInt(currentCoordinate[1]);
            map.put(name, new At(new Point(x, y)));
        } else if (parts[2].equals("between")) { // Between
            map.put(name, new Between(parts[3], parts[5]));
        } else { // From
            String[] currentCoordinate = parts[2].split(",");
            int x = Integer.parseInt(currentCoordinate[0]);
            int y = Integer.parseInt(currentCoordinate[1]);
            map.put(name, new From(new Vector(x, y), parts[4]));
        }
    }

    // Start at SHOVEL, backtrack the coordinates that are needed
    Point result = resolve(start, map);

    return result;
}

Point resolve(String name, Map<String, Data> map) {
    Data data = map.get(name);

    if (data == null) {
        throw new IllegalArgumentException("Unknown name: " + name);
    }

    if (data instanceof At at) {
        return at.point();
    } else if (data instanceof From from) {
        Point parentPoint = resolve(from.value(), map);
        return parentPoint.add(from.vector());
    } else if (data instanceof Between between) {
        Point firstPoint = resolve(between.first(), map);
        Point secondPoint = resolve(between.second(), map);
        return firstPoint.findHalfway(secondPoint);
    }

    throw new IllegalStateException("Unknown data type");
}

sealed interface Data permits At, From, Between {
}

record Point(int x, int y) {
    @Override
    public String toString() {
        return "Point" + "(" + x + "," + y + ")";
    }

    Point add(Vector v) {
        return new Point(x + v.x(), y + v.y());
    }

    Point findHalfway(Point other) {
        return new Point((x + other.x) / 2, (y + other.y) / 2);
    }
}

record Vector(int x, int y) {
    @Override
    public String toString() {
        return "Vec" + "(" + x + "," + y + ")";
    }
}

record From(Vector vector, String value) implements Data {
    @Override
    public String toString() {
        return vector.toString() + " from " + value;
    }
}

record At(Point point) implements Data {
    @Override
    public String toString() {
        return point.toString() + " at";
    }
}

record Between(String first, String second) implements Data {
    @Override
    public String toString() {
        return "between " + first + " and " + second;
    }
}
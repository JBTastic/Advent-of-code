import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.io.IOException;
import java.util.Map;
import org.apache.commons.math3.linear.Array2DRowRealMatrix;
import org.apache.commons.math3.linear.RealMatrix;
import org.apache.commons.math3.linear.SingularValueDecomposition;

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

    // Part 2
    actual = part2(example, "SHOVEL");
    assert actual.equals(expected) : "Part 2 failed: Expected " + expected + ", got " + actual;
    System.out.println("Part 2: " + part2(input, "X"));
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

Point part2(String input, String target) {
    List<String> lines = input.lines().toList();
    Map<String, Integer> index = new HashMap<>();

    // Give every name a column number
    // The matrix will have a row for each line of input and a column for each name
    // So a name that has multiple definitions will have multiple rows
    for (String line : lines) {
        String[] parts = line.strip().split("\\s+");
        index.putIfAbsent(parts[0], index.size());
        if (parts[2].equals("between")) {
            index.putIfAbsent(parts[3], index.size());
            index.putIfAbsent(parts[5], index.size());
        } else if (!parts[2].equals("at")) {
            index.putIfAbsent(parts[4], index.size());
        }
    }

    // Initialize a matrix A and a vector b (technically also a matrix)
    RealMatrix A = new Array2DRowRealMatrix(lines.size(), index.size());
    RealMatrix b = new Array2DRowRealMatrix(lines.size(), 2); // column 0 = x, column 1 = y

    // Fill the matrix A and vector b based on the input lines
    for (int lineIndex = 0; lineIndex < lines.size(); lineIndex++) {
        String[] parts = lines.get(lineIndex).strip().split("\\s+");
        int name = index.get(parts[0]);
        if (parts[2].equals("at")) { // P = c
            String[] coordinate = parts[3].split(",");
            A.addToEntry(lineIndex, name, 1);
            b.setEntry(lineIndex, 0, Integer.parseInt(coordinate[0]));
            b.setEntry(lineIndex, 1, Integer.parseInt(coordinate[1]));
        } else if (parts[2].equals("between")) { // 2P - A - B = 0
            A.addToEntry(lineIndex, name, 2);
            A.addToEntry(lineIndex, index.get(parts[3]), -1);
            A.addToEntry(lineIndex, index.get(parts[5]), -1);
        } else { // P - Q = v
            String[] vector = parts[2].split(",");
            A.addToEntry(lineIndex, name, 1);
            A.addToEntry(lineIndex, index.get(parts[4]), -1);
            b.setEntry(lineIndex, 0, Integer.parseInt(vector[0]));
            b.setEntry(lineIndex, 1, Integer.parseInt(vector[1]));
        }
    }

    // Solve the whole system of equations using the library
    RealMatrix solution = new SingularValueDecomposition(A).getSolver().solve(b);

    int targetIndex = index.get(target);
    return new Point((int) Math.round(solution.getEntry(targetIndex, 0)),
            (int) Math.round(solution.getEntry(targetIndex, 1)));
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
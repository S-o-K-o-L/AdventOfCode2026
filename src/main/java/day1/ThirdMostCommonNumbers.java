package day1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class ThirdMostCommonNumbers {
    private static final Path INPUT_PATH = Path.of("src/main/java/day1/day1.txt");
    private static final int TOP_COUNT = 3;

    public static void main(String[] args) throws IOException {
        List<String> lines = Files.readAllLines(INPUT_PATH);

        Map<Integer, Long> counts = lines.stream()
                .map(String::trim)
                .filter(line -> !line.isEmpty())
                .map(Integer::parseInt)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));


        System.out.println(productOfTop(counts, Comparator.naturalOrder()));
        System.out.println(productOfTop(counts, Comparator.reverseOrder()));
    }

    private static long productOfTop(Map<Integer, Long> counts,
                                      Comparator<Long> order) {
        return counts.entrySet().stream()
                .sorted(Map.Entry.comparingByValue(order))
                .limit(TOP_COUNT)
                .mapToLong(Map.Entry::getKey)
                .reduce(1, (a, b) -> a * b);
    }
}

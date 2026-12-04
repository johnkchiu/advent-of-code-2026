package aoc.days;

import aoc.Day;

import java.util.Comparator;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Day01 implements Day {
    @Override
    public Object part1(String input) {
        return productOfThree(input, Map.Entry.<Integer, Long>comparingByValue().reversed());
    }

    @Override
    public Object part2(String input) {
        return productOfThree(input, Map.Entry.comparingByValue());
    }

    private static Map<Integer, Long> countIds(String input) {
        return input.lines()
                .map(String::strip)
                .filter(line -> !line.isEmpty())
                .map(Integer::parseInt)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
    }

    // Ties on count are broken by the smaller ID.
    private static int productOfThree(String input, Comparator<Map.Entry<Integer, Long>> byCount) {
        var ids = countIds(input).entrySet().stream()
                .sorted(byCount.thenComparing(Map.Entry.comparingByKey()))
                .limit(3)
                .map(Map.Entry::getKey)
                .toList();

        if (ids.size() < 3) {
            throw new IllegalArgumentException("Expected at least three distinct values");
        }

        return ids.stream().mapToInt(Integer::intValue).reduce(1, Math::multiplyExact);
    }
}

package aoc.days;

import aoc.Day;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Day01 implements Day {
    @Override
    public Object part1(String input) {
        Map<Integer, Long> counts = input.lines()
                .map(String::strip)
                .filter(line -> !line.isEmpty())
                .map(Integer::parseInt)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        List<Integer> top3 = counts.entrySet().stream()
                .sorted(Map.Entry.<Integer, Long>comparingByValue().reversed().thenComparing(Map.Entry.comparingByKey()))
                .limit(3)
                .map(Map.Entry::getKey)
                .toList();

        if (top3.size() < 3) {
            throw new IllegalArgumentException("Expected at least three distinct values");
        }

        return top3.stream().mapToInt(Integer::intValue).reduce(1, Math::multiplyExact);
    }

    @Override
    public Object part2(String input) {
        return null;
    }
}

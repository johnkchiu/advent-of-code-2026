package aoc.days;

import aoc.Day;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class Day01 implements Day {
    @Override
    public Object part1(String input) {
        // read input and parse by newline
        // for each new line, we'll create a hash of the # and count the number of times it appears
        // we'll then sort the hash for the top 3 values
        // return the product of the top 3 values

        Map<Integer, Integer> counts = new HashMap<>();
        input.lines()
                .map(String::strip)
                .filter(line -> !line.isEmpty())
                .map(Integer::parseInt)
                .forEach(value -> counts.merge(value, 1, Integer::sum));

        if (counts.size() < 3) {
            throw new IllegalArgumentException("Expected at least three distinct values");
        }

        return counts.entrySet().stream()
                .sorted(Comparator.<Map.Entry<Integer, Integer>>comparingInt(Map.Entry::getValue)
                        .reversed()
                        .thenComparingInt(Map.Entry::getKey))
                .limit(3)
                .mapToInt(Map.Entry::getKey)
                .reduce(1, Math::multiplyExact);
    }

    @Override
    public Object part2(String input) {
        return null;
    }
}

package aoc.days;

import aoc.Day;

import java.util.Arrays;

/** Example day: sums the numbers (part 1) and finds the max (part 2). Replace with the real puzzle. */
public class Day01 implements Day {
    @Override
    public Object part1(String input) {
        return numbers(input).sum();
    }

    @Override
    public Object part2(String input) {
        return numbers(input).max().orElseThrow();
    }

    private static java.util.stream.IntStream numbers(String input) {
        return Arrays.stream(input.split("\\R")).mapToInt(Integer::parseInt);
    }
}

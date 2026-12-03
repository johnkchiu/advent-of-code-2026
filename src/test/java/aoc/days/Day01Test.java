package aoc.days;

import static org.junit.jupiter.api.Assertions.assertEquals;

import aoc.Input;
import org.junit.jupiter.api.Test;

class Day01Test {
    private final Day01 day = new Day01();
    private final String sample = Input.read(1, true);

    @Test
    void part1() {
        assertEquals(6, day.part1(sample));
    }

    @Test
    void part2() {
        assertEquals(3, day.part2(sample));
    }
}

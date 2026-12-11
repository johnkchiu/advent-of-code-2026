package aoc.days;

import static org.junit.jupiter.api.Assertions.assertEquals;

import aoc.Input;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class Day02Test {
    private final Day02 day = new Day02();
    private final String waypoints = Input.read(2, true);

    @ParameterizedTest
    @CsvSource({"obbvb,16", "roygbv,11", "vbgyor,30", "vvvvvv,35"})
    void part1(String program, long expected) {
        assertEquals(expected, day.distance(waypoints, program));
    }

    @ParameterizedTest
    @CsvSource({"rybryb,32", "vrvbvg,33", "groovyyoyo,55", "roygbvroygbvroygbv,103"})
    void part2(String program, long expected) {
        assertEquals(expected, day.distance(waypoints, day.rearrange(waypoints, program)));
    }

    @Test
    void rearrange() {
        assertEquals("rrbbyy", day.rearrange(waypoints, "rybryb"));
    }
}

package aoc.days;

import aoc.Day;

public class Day02 implements Day {
    @Override
    public Object part1(String input) {
        return distance("roygbv", input.strip());
    }

    long distance(String waypoints, String program) {
        int pos = 0;
        long total = 0;
        for (char c : program.toCharArray()) {
            if (waypoints.indexOf(c) < 0) {
                throw new IllegalArgumentException("Unknown waypoint: " + c);
            }
            do {
                pos = (pos + 1) % waypoints.length();
                total++;
            } while (waypoints.charAt(pos) != c);
        }
        return total;
    }

    @Override
    public Object part2(String input) {
        return distance("roygbv", rearrange("roygbv", input.strip()));
    }

    String rearrange(String waypoints, String program) {
        int n = waypoints.length();
        int[] left = new int[n];
        for (char c : program.toCharArray()) {
            int i = waypoints.indexOf(c);
            if (i < 0) {
                throw new IllegalArgumentException("Unknown waypoint: " + c);
            }
            left[i]++;
        }
        StringBuilder out = new StringBuilder();
        int pos = 0;
        for (int k = 0; k < program.length(); k++) {
            int d = n;
            while (left[(pos + d) % n] == 0) {
                d--;
            }
            pos = (pos + d) % n;
            left[pos]--;
            out.append(waypoints.charAt(pos));
        }
        return out.toString();
    }
}

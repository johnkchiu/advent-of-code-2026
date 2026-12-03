package aoc;

import java.util.function.Function;

public final class Runner {
    private Runner() {}

    public static void main(String[] args) throws Exception {
        if (args.length == 0) {
            System.err.println("Usage: ./gradlew run --args \"<day> [--sample]\"");
            System.exit(1);
        }
        int n = Integer.parseInt(args[0]);
        boolean sample = args.length > 1 && args[1].equals("--sample");

        String className = "aoc.days.Day%02d".formatted(n);
        Day day = (Day) Class.forName(className).getDeclaredConstructor().newInstance();
        String input = Input.read(n, sample);

        System.out.printf("Day %02d%s%n", n, sample ? " (sample)" : "");
        run("Part 1", input, day::part1);
        run("Part 2", input, day::part2);
    }

    private static void run(String label, String input, Function<String, Object> part) {
        long start = System.nanoTime();
        Object result = part.apply(input);
        double ms = (System.nanoTime() - start) / 1_000_000.0;
        System.out.printf("%s: %s (%.2f ms)%n", label, result, ms);
    }
}

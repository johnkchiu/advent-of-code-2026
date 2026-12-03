package aoc;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class Input {
    private Input() {}

    public static String read(int day, boolean sample) {
        Path path = Path.of("inputs", "day%02d%s.txt".formatted(day, sample ? "_sample" : ""));
        try {
            return Files.readString(path).stripTrailing();
        } catch (IOException e) {
            throw new UncheckedIOException("Cannot read " + path.toAbsolutePath(), e);
        }
    }
}

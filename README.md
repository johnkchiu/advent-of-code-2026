# Advent of Code 2026

Java 25 + Gradle solutions for [Advent of Code 2026](https://adventofcode.com/2026).

## Usage

```bash
./gradlew newDay -Pday=3                  # scaffold a new day
./gradlew test                            # run all tests
./gradlew test --tests aoc.days.Day03Test # run only day 3 tests
./gradlew run --args "3"                  # run day 3 on inputs/day03.txt
./gradlew run --args "3 --sample"         # run day 3 on inputs/day03_sample.txt
```

Paste your puzzle input into `inputs/dayNN.txt` (gitignored). Sample inputs `inputs/dayNN_sample.txt` are committed.

## Layout

- `src/main/java/aoc/Day.java` – interface with `part1` / `part2`
- `src/main/java/aoc/Runner.java` – entry point, finds `aoc.days.DayNN` by name, prints results and timing
- `src/main/java/aoc/Input.java` – reads input files from `inputs/`
- `src/main/java/aoc/days/` – one class per day
- `src/test/java/aoc/days/` – one test per day

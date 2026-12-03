# Agent Guidelines

Advent of Code 2026 solutions in Java 25 with Gradle (Kotlin DSL).

## Commands

```bash
./gradlew test                          # run all tests
./gradlew run --args "3"                # run day 3 with inputs/day03.txt
./gradlew run --args "3 --sample"       # run day 3 with inputs/day03_sample.txt
./gradlew newDay -Pday=3                # scaffold Day03, its test and input files
```

## Conventions

- Each day is `src/main/java/aoc/days/DayNN.java` (zero-padded) implementing `aoc.Day`.
- Days are found by reflection from the name; there is no registry to edit.
- `part1`/`part2` take the raw input string and return the answer (`Object`).
- Tests live in `src/test/java/aoc/days/DayNNTest.java` and assert the puzzle's sample answers.
- Inputs are read from `inputs/` at runtime. Real inputs (`dayNN.txt`) are gitignored; never commit them. Sample files (`dayNN_sample.txt`) are committed.
- Keep solutions simple; add shared helpers only when a second day needs them.

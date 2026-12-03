# Agent Guidelines

Advent of Code 2026, Java 25 toolchain + Gradle (Kotlin DSL).

## Commands

- `./gradlew test` (one class: `./gradlew test --tests aoc.days.Day03Test`)
- `./gradlew run --args "3"` or `--args "3 --sample"`
- `./gradlew newDay -Pday=3` scaffolds `Day03`, `Day03Test`, `inputs/day03.txt` and `inputs/day03_sample.txt`; it skips files that already exist

## Conventions

- Days are `aoc.days.DayNN` (public, zero-padded, no-arg constructor) implementing `aoc.Day`. `Runner` loads them reflectively by name; there is no registry to edit.
- Inputs are read at runtime from `inputs/` relative to the working directory (project root), so no rebuild is needed after pasting an input.
- Never commit real `inputs/dayNN.txt` (gitignored). Commit `dayNN_sample.txt`.
- Scaffolded tests are `@Disabled`; fill in the sample answers and remove it.
- `Day01` is only an example; replace it with the real puzzle.

plugins {
    java
    application
}

repositories {
    mavenCentral()
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.11.4"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

application {
    mainClass = "aoc.Runner"
}

tasks.test {
    useJUnitPlatform()
}

tasks.register("newDay") {
    group = "aoc"
    description = "Scaffold a day: ./gradlew newDay -Pday=3"
    doLast {
        val n = (project.findProperty("day") as String?)?.toIntOrNull()
            ?: throw GradleException("Usage: ./gradlew newDay -Pday=N")
        val dd = "%02d".format(n)
        val files = mapOf(
            file("src/main/java/aoc/days/Day$dd.java") to """
                |package aoc.days;
                |
                |import aoc.Day;
                |
                |public class Day$dd implements Day {
                |    @Override
                |    public Object part1(String input) {
                |        return null;
                |    }
                |
                |    @Override
                |    public Object part2(String input) {
                |        return null;
                |    }
                |}
                |""".trimMargin(),
            file("src/test/java/aoc/days/Day${dd}Test.java") to """
                |package aoc.days;
                |
                |import static org.junit.jupiter.api.Assertions.assertEquals;
                |
                |import aoc.Input;
                |import org.junit.jupiter.api.Disabled;
                |import org.junit.jupiter.api.Test;
                |
                |class Day${dd}Test {
                |    private final Day$dd day = new Day$dd();
                |    private final String sample = Input.read($n, true);
                |
                |    @Test
                |    @Disabled("fill in expected sample answer")
                |    void part1() {
                |        assertEquals(null, day.part1(sample));
                |    }
                |
                |    @Test
                |    @Disabled("fill in expected sample answer")
                |    void part2() {
                |        assertEquals(null, day.part2(sample));
                |    }
                |}
                |""".trimMargin(),
            file("inputs/day$dd.txt") to "",
            file("inputs/day${dd}_sample.txt") to "",
        )
        files.forEach { (f, content) ->
            if (f.exists()) {
                println("skip (exists): ${f.relativeTo(projectDir)}")
            } else {
                f.parentFile.mkdirs()
                f.writeText(content)
                println("created: ${f.relativeTo(projectDir)}")
            }
        }
    }
}

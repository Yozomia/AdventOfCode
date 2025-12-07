package util;

public enum Day {
    DAY1("Day1"),
    DAY2("Day2"),
    DAY3("Day3"),
    DAY4("Day4"),
    DAY5("Day5"),
    DAY6("Day6"),
    DAY7("Day7"),
    DAY8("Day8"),
    DAY9("Day9"),
    DAY10("Day10"),
    DAY11("Day11"),
    DAY12("Day12");

    private final String name;

    // Enum constructors must be private or package-private
    private Day(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }
}

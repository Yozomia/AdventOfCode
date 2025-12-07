package util;

public enum Filename {
    INPUTTEST("input0.txt"),
    INPUT("input.txt");

    private final String name;

    // Enum constructors must be private or package-private
    private Filename(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }
}

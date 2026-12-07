package org.example.model;

public class Signal {
    public static final Signal GREEN = new Signal(5, "Зелёный");
    public static final Signal YELLOW = new Signal(2, "Жёлтый");
    public static final Signal RED = new Signal(5, "Красный");

    private final int seconds;
    private final String title;

    private Signal(int seconds, String title) {
        this.seconds = seconds;
        this.title = title;
    }

    public int getSeconds() {
        return seconds;
    }

    public String getTitle() {
        return title;
    }
}

package com.example.a27100051_emotilog.model;

// Immutable model for one summary row (emoji + label + count + percent)
// Keeps adapter data concise and testable
public class SummaryRow {
    private final String emoji;
    private final String label;
    private final int count;
    private final int percent;

    public SummaryRow(String emoji, String label, int count, int percent) {
        this.emoji = emoji;
        this.label = label;
        this.count = count;
        this.percent = percent;
    }

    public String getEmoji() {
        return emoji;
    }

    public String getLabel() {
        return label;
    }

    public int getCount() {
        return count;
    }

    public int getPercent() {
        return percent;
    }
}

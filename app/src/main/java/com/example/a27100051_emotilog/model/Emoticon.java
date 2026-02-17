package com.example.a27100051_emotilog.model;

// Immutable model for a preset "emoticon" (basically button + emoji + label)
// Centralizes preset definition fields for reuse in main and summary UI
public class Emoticon {
    private final int buttonId;
    private final int emojiResId;
    private final int labelResId;

    public Emoticon(int buttonId, int emojiResId, int labelResId) {
        this.buttonId = buttonId;
        this.emojiResId = emojiResId;
        this.labelResId = labelResId;
    }

    public int getButtonId() {
        return buttonId;
    }

    public int getEmojiResId() {
        return emojiResId;
    }

    public int getLabelResId() {
        return labelResId;
    }
}

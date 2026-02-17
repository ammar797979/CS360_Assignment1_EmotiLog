package com.example.a27100051_emotilog.model;

// Immutable model for one logged event row (label + timestamp)
// Keeps DB row data structured and type-safe
public class EmotionEvent {
    private final long id;
    private final String label;
    private final long timestamp;

    public EmotionEvent(long id, String label, long timestamp) {
        this.id = id;
        this.label = label;
        this.timestamp = timestamp;
    }

    public long getId() {
        return id;
    }

    public String getLabel() {
        return label;
    }

    public long getTimestamp() {
        return timestamp;
    }
}

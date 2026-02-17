package com.example.a27100051_emotilog.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.a27100051_emotilog.model.EmotionEvent;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// SQLite helper for storing and querying logged emotion-related events
// Simple local persistence
// schema migrations are simply drop/recreate for now

public class EmotionDbHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "emotion.db";
    private static final int DB_VERSION = 1;

    private static final String TABLE_EVENTS = "emotion_events";
    private static final String COL_ID = "id";
    private static final String COL_LABEL = "emoji_label";
    private static final String COL_TIMESTAMP = "timestamp";

    private static final String SQL_CREATE_TABLE = "CREATE TABLE " + TABLE_EVENTS + " (" +
            COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COL_LABEL + " TEXT NOT NULL, " +
            COL_TIMESTAMP + " INTEGER NOT NULL" +
            ")";
    public EmotionDbHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(SQL_CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int old_V, int new_V) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_EVENTS);
        onCreate(db);
    }

    public long insertEvent(String label, long timestamp) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_LABEL, label);
        values.put(COL_TIMESTAMP, timestamp);
        return db.insert(TABLE_EVENTS, null, values);
    }

    public List<EmotionEvent> getEventsForDay(long startMillis, long endMillis) {
        SQLiteDatabase db = getReadableDatabase();
        List<EmotionEvent> events = new ArrayList<>();

        String sql = "SELECT " + COL_ID + ", " + COL_LABEL + ", " + COL_TIMESTAMP +
                " FROM " + TABLE_EVENTS +
                " WHERE " + COL_TIMESTAMP + " BETWEEN ? AND ?" +
                " ORDER BY " + COL_TIMESTAMP + " ASC";

        Cursor cursor = db.rawQuery(sql, new String[]{
                String.valueOf(startMillis),
                String.valueOf(endMillis)
        });
        try {
            while (cursor.moveToNext()) {
                long id = cursor.getLong(cursor.getColumnIndexOrThrow(COL_ID));
                String label = cursor.getString(cursor.getColumnIndexOrThrow(COL_LABEL));
                long timestamp = cursor.getLong(cursor.getColumnIndexOrThrow(COL_TIMESTAMP));
                events.add(new EmotionEvent(id, label, timestamp));
            }
        } finally {
            cursor.close();
        }

        return events;
    }

    public Map<String, Integer> getCountsForDay(long startMillis, long endMillis) {
        SQLiteDatabase db = getReadableDatabase();
        Map<String, Integer> counts = new HashMap<>();

        String sql = "SELECT " + COL_LABEL + ", COUNT(*) AS count" +
                " FROM " + TABLE_EVENTS +
                " WHERE " + COL_TIMESTAMP + " BETWEEN ? AND ?" +
                " GROUP BY " + COL_LABEL;

        Cursor cursor = db.rawQuery(sql, new String[]{
                String.valueOf(startMillis),
                String.valueOf(endMillis)
        });
        try {
            int labelIndex = cursor.getColumnIndexOrThrow(COL_LABEL);
            int countIndex = cursor.getColumnIndexOrThrow("count");
            while (cursor.moveToNext()) {
                String label = cursor.getString(labelIndex);
                int count = cursor.getInt(countIndex);
                counts.put(label, count);
            }
        } finally {
            cursor.close();
        }

        return counts;
    }
}
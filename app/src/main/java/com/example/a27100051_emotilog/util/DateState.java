package com.example.a27100051_emotilog.util;

import java.util.Calendar;

// Shared day state for all screens, with helpers for daily bounds
// Keeps date navigation consistent across activities
// State resets to today since only kept in memory, could be considered an outstanding issue, but I'd argue
// its better UX
public final class DateState {
    private static final Calendar CURRENT_DAY = Calendar.getInstance();

    private DateState() {
    }

    public static Calendar getCurrentDay() {
        return (Calendar) CURRENT_DAY.clone();
    }

    public static void setCurrentDay(Calendar calendar) {
        if (calendar == null) {
            return;
        }
        CURRENT_DAY.setTimeInMillis(calendar.getTimeInMillis());
    }

    public static long getStartOfDayMillis(Calendar day) {
        Calendar cal = (Calendar) day.clone();
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTimeInMillis();
    }

    public static long getEndOfDayMillis(Calendar day) {
        Calendar cal = (Calendar) day.clone();
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        cal.add(Calendar.DAY_OF_MONTH, 1);
        cal.add(Calendar.MILLISECOND, -1);
        return cal.getTimeInMillis();
    }
}

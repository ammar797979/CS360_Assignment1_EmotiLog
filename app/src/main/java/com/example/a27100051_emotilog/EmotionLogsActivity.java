package com.example.a27100051_emotilog;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.a27100051_emotilog.data.EmotionDbHelper;
import com.example.a27100051_emotilog.model.EmotionEvent;
import com.example.a27100051_emotilog.util.DateState;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

// Logs screen: shows console-style emotion log for the selected day
// Format rules could move to a helper if needed

// Activity that hosts the console-style log list.
public class EmotionLogsActivity extends AppCompatActivity {
    private EmotionDbHelper dbHelper;
    private Calendar currentDay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_event_list);

        dbHelper = new EmotionDbHelper(this);
        currentDay = DateState.getCurrentDay();

        Button btnPrev = findViewById(R.id.btnPrevDayDate);
        Button btnNext = findViewById(R.id.btnNextDayDate);

        btnPrev.setOnClickListener(v -> {
            currentDay.add(Calendar.DAY_OF_MONTH, -1);
            DateState.setCurrentDay(currentDay);
            updateDayTitle();
            loadLogsForDay();
        });

        btnNext.setOnClickListener(v -> {
            currentDay.add(Calendar.DAY_OF_MONTH, 1);
            DateState.setCurrentDay(currentDay);
            updateDayTitle();
            loadLogsForDay();
        });

        updateDayTitle();
        loadLogsForDay();
    }

    @Override
    protected void onResume() {
        super.onResume();
        currentDay = DateState.getCurrentDay();
        updateDayTitle();
        loadLogsForDay();
    }

    private void updateDayTitle() {
        SimpleDateFormat sdf = new SimpleDateFormat("EEEE, MMM d", Locale.getDefault());
        String formatted = sdf.format(currentDay.getTime());
        TextView txtDayDate = findViewById(R.id.txtDayDate);
        txtDayDate.setText(formatted);
    }

    private void loadLogsForDay() {
        long startMillis = DateState.getStartOfDayMillis(currentDay);
        long endMillis = DateState.getEndOfDayMillis(currentDay);

        List<EmotionEvent> events = dbHelper.getEventsForDay(startMillis, endMillis);
        TextView txtConsole = findViewById(R.id.txtConsole);
        ScrollView scrollView = findViewById(R.id.scrollable_console);

        StringBuilder builder = new StringBuilder();
        if (events.isEmpty()) {
            builder.append(getString(R.string.console_lorem_ipsum));
        } else {
            SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss", Locale.getDefault());
            for (EmotionEvent event : events) {
                String time = timeFormat.format(event.getTimestamp());
                builder.append(event.getLabel())
                        .append(" at ")
                        .append(time)
                        .append("\n");
            }
        }

        txtConsole.setText(builder.toString());
        scrollView.post(() -> scrollView.fullScroll(ScrollView.FOCUS_DOWN));
    }
}

package com.example.a27100051_emotilog;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.a27100051_emotilog.adapter.SummaryAdapter;
import com.example.a27100051_emotilog.data.EmoticonCatalog;
import com.example.a27100051_emotilog.data.EmotionDbHelper;
import com.example.a27100051_emotilog.model.Emoticon;
import com.example.a27100051_emotilog.model.SummaryRow;
import com.example.a27100051_emotilog.util.DateState;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.Map;

// Summary screen: shows per-emoji-click counts and percentages for selected day
// Separates visualization from logging

// Activity that shows the summary rows.
public class SummaryActivity extends AppCompatActivity {
    private EmotionDbHelper dbHelper;
    private SummaryAdapter adapter;
    private Calendar currentDay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        dbHelper = new EmotionDbHelper(this);
        currentDay = DateState.getCurrentDay();

        RecyclerView recyclerView = findViewById(R.id.recyclerSummary);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new SummaryAdapter();
        recyclerView.setAdapter(adapter);

        Button btnPrev = findViewById(R.id.btnPrevDayDate);
        Button btnNext = findViewById(R.id.btnNextDayDate);

        btnPrev.setOnClickListener(v -> {
            currentDay.add(Calendar.DAY_OF_MONTH, -1);
            DateState.setCurrentDay(currentDay);
            updateDayTitle();
            loadSummaryForDay();
        });

        btnNext.setOnClickListener(v -> {
            currentDay.add(Calendar.DAY_OF_MONTH, 1);
            DateState.setCurrentDay(currentDay);
            updateDayTitle();
            loadSummaryForDay();
        });

        updateDayTitle();
        loadSummaryForDay();
    }

    @Override
    protected void onResume() {
        super.onResume();
        currentDay = DateState.getCurrentDay();
        updateDayTitle();
        loadSummaryForDay();
    }

    private void updateDayTitle() {
        SimpleDateFormat sdf = new SimpleDateFormat("EEEE, MMM d", Locale.getDefault());
        String formatted = sdf.format(currentDay.getTime());
        TextView txtDayDate = findViewById(R.id.txtDayDate);
        txtDayDate.setText(formatted);
    }

    private void loadSummaryForDay() {
        long startMillis = DateState.getStartOfDayMillis(currentDay);
        long endMillis = DateState.getEndOfDayMillis(currentDay);
        Map<String, Integer> counts = dbHelper.getCountsForDay(startMillis, endMillis);

        int total = 0;
        for (int count : counts.values()) {
            total += count;
        }

        List<SummaryRow> rows = new ArrayList<>();
        for (Emoticon emoticon : EmoticonCatalog.getAll()) {
            String emoji = getString(emoticon.getEmojiResId());
            String label = getString(emoticon.getLabelResId());
            int count = counts.getOrDefault(label, 0);
            int percent = total > 0 ? Math.round((count * 100f) / total) : 0;
            rows.add(new SummaryRow(emoji, label, count, percent));
        }

        adapter.setRows(rows);
    }
}

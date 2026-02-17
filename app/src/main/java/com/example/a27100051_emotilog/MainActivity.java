package com.example.a27100051_emotilog;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.a27100051_emotilog.data.EmoticonCatalog;
import com.example.a27100051_emotilog.data.EmotionDbHelper;
import com.example.a27100051_emotilog.model.Emoticon;
import com.example.a27100051_emotilog.util.DateState;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.components.Legend;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.Map;

// Main screen: emoji logging + daily pie chart; load UI + delegate storage to DB helper
// Central entry point / home page
// Could move chart styling into a dedicated helper if it grows, felt too lazy to do it since I've already spent enough hours on this

public class MainActivity extends AppCompatActivity {
    private PieChart pieChart;
    private EmotionDbHelper dbHelper;
    private Calendar currentDay;

    private void setupEmoji(TextView button, String description) {
        button.setOnClickListener(v -> logEmotion(description));
        button.setOnLongClickListener(v -> {
            Toast.makeText(this, description, Toast.LENGTH_SHORT).show();
            return true;
        });
    }

    private long buildTimestampForSelectedDay() {
        Calendar now = Calendar.getInstance();
        Calendar selected = (Calendar) currentDay.clone();
        selected.set(Calendar.HOUR_OF_DAY, now.get(Calendar.HOUR_OF_DAY));
        selected.set(Calendar.MINUTE, now.get(Calendar.MINUTE));
        selected.set(Calendar.SECOND, now.get(Calendar.SECOND));
        selected.set(Calendar.MILLISECOND, now.get(Calendar.MILLISECOND));
        return selected.getTimeInMillis();
    }

    private void logEmotion(String description) {
        long timestamp = buildTimestampForSelectedDay();
        dbHelper.insertEvent(description, timestamp);
        updatePieChart();
    }

    private void setupPieChart() {
        // I chose to show counts for now due to assignment requirements, but can easily switch to percent values by changing the false to true
        pieChart.setUsePercentValues(false);
        pieChart.getDescription().setEnabled(false);
        pieChart.setDrawHoleEnabled(false);
        pieChart.setEntryLabelColor(Color.parseColor("#FFFFFF"));
    }

    private void updatePieChart() {
        long startMillis = DateState.getStartOfDayMillis(currentDay);
        long endMillis = DateState.getEndOfDayMillis(currentDay);
        Map<String, Integer> counts = dbHelper.getCountsForDay(startMillis, endMillis);

        List<PieEntry> entries = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : counts.entrySet()) {
            entries.add(new PieEntry(entry.getValue(), entry.getKey()));
        }
        PieDataSet dataSet = new PieDataSet(entries, "");
        int[] colors = new int[]{
                ContextCompat.getColor(this, R.color.pie_blood_red),
                ContextCompat.getColor(this, R.color.pie_rusty_spice),
                ContextCompat.getColor(this, R.color.pie_burnt_caramel),
                ContextCompat.getColor(this, R.color.pie_forest_moss),
                ContextCompat.getColor(this, R.color.pie_black_forest),
                ContextCompat.getColor(this, R.color.pie_dark_teal),
                ContextCompat.getColor(this, R.color.pie_dark_amethyst),
                ContextCompat.getColor(this, R.color.pie_deep_purple),
                ContextCompat.getColor(this, R.color.pie_cherry_rose)
        };
        dataSet.setColors(colors);
        PieData data = new PieData(dataSet);
        data.setValueTextColor(Color.CYAN);
        data.setValueTextSize(12f);

        pieChart.setData(data);
        pieChart.invalidate(); // refresh
    }

    private void updateDayTitle() {
        SimpleDateFormat sdf = new SimpleDateFormat("EEEE, MMM d", Locale.getDefault());
        String formatted = sdf.format(currentDay.getTime());
        TextView txtDayDate = findViewById(R.id.txtDayDate);
        txtDayDate.setText(formatted);
    }

    private void loadLogsForDay() {
        updatePieChart();
    }

    @Override
    protected void onResume() {
        super.onResume();
        currentDay = DateState.getCurrentDay();
        updateDayTitle();
        loadLogsForDay();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Window window = getWindow();
        window.setStatusBarColor(ContextCompat.getColor(this, R.color.background_light));
        View decorView = window.getDecorView();
        decorView.setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);

        dbHelper = new EmotionDbHelper(this);
        currentDay = DateState.getCurrentDay();
        pieChart = findViewById(R.id.pieChart);

        setupPieChart();
        Legend legend = pieChart.getLegend();
        legend.setTextColor(Color.WHITE);
        legend.setTextSize(12f);

        legend.setVerticalAlignment(Legend.LegendVerticalAlignment.BOTTOM);
        legend.setHorizontalAlignment(Legend.LegendHorizontalAlignment.CENTER);
        legend.setOrientation(Legend.LegendOrientation.HORIZONTAL);
        legend.setDrawInside(false);

        for (Emoticon emoticon : EmoticonCatalog.getAll()) {
            TextView emojiView = findViewById(emoticon.getButtonId());
            if (emojiView != null) {
                setupEmoji(emojiView, getString(emoticon.getLabelResId()));
            }
        }

        updateDayTitle();
        loadLogsForDay();

        Button btnPrev = findViewById(R.id.btnPrevDayDate);
        Button btnNext = findViewById(R.id.btnNextDayDate);
        Button btnViewEvents = findViewById(R.id.btnViewEvents);
        Button btnViewSummary = findViewById(R.id.btnViewSummary);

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

        btnViewEvents.setOnClickListener(v -> {
            Intent intent = new Intent(this, EmotionLogsActivity.class);
            startActivity(intent);
        });

        btnViewSummary.setOnClickListener(v -> {
            Intent intent = new Intent(this, SummaryActivity.class);
            startActivity(intent);
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
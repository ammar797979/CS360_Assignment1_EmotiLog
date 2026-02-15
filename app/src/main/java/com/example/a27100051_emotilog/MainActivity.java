package com.example.a27100051_emotilog;

import android.graphics.Color;
import android.os.Bundle;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.view.Window;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.components.Legend;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.utils.ColorTemplate;

import org.w3c.dom.Text;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class MainActivity extends AppCompatActivity {
    private TextView txtConsole;
    private PieChart pieChart;
    private Map<String, Map<String, Integer>> logsByDay = new HashMap<>();
    private Calendar currentDay = Calendar.getInstance();

    private void setupEmoji(TextView button, String description) {
        button.setOnClickListener(v -> logEmotion(description));
        button.setOnLongClickListener(v -> {
            Toast.makeText(this, description, Toast.LENGTH_SHORT).show();
            return true;
        });
    }

    private void logEmotion(String description) {
        String dayKey = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(currentDay.getTime());
        logsByDay.putIfAbsent(dayKey, new HashMap<>());
        Map<String, Integer> counts = logsByDay.get(dayKey);

        counts.put(description, counts.getOrDefault(description, 0) + 1);
        updatePieChart();

        long timestamp = System.currentTimeMillis();
        String logLine = description + " at " + new Date(timestamp) + "\n";
        txtConsole.append(logLine);
        final ScrollView scrollView = findViewById(R.id.scrollable_console);
        scrollView.post(() -> scrollView.fullScroll(View.FOCUS_DOWN));
    }

    private void setupPieChart() {
        // I chose to show counts for now due to assignment requirements, but can easily switch to percent values by changing the false to true
        pieChart.setUsePercentValues(false);
        pieChart.getDescription().setEnabled(false);
        pieChart.setDrawHoleEnabled(false);
        pieChart.setEntryLabelColor(Color.parseColor("#FFFFFF"));
    }

    private void updatePieChart() {
        String dayKey = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(currentDay.getTime());
        Map<String, Integer> counts = logsByDay.getOrDefault(dayKey, new HashMap<>());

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
        String dayKey = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(currentDay.getTime());

        Map<String, Integer> counts = logsByDay.getOrDefault(dayKey, new HashMap<>());
        updatePieChart();

        txtConsole.setText("");
        if (counts.isEmpty()){
            txtConsole.append("No logs for this day yet\n");
        }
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

        txtConsole = findViewById(R.id.txtConsole);
        txtConsole.setMovementMethod(new ScrollingMovementMethod());
        pieChart = findViewById(R.id.pieChart);

        setupPieChart();
        Legend legend = pieChart.getLegend();
        legend.setTextColor(Color.WHITE);
        legend.setTextSize(12f);

        legend.setVerticalAlignment(Legend.LegendVerticalAlignment.BOTTOM);
        legend.setHorizontalAlignment(Legend.LegendHorizontalAlignment.CENTER);
        legend.setOrientation(Legend.LegendOrientation.HORIZONTAL);
        legend.setDrawInside(false);

        setupEmoji(findViewById(R.id.btnEyebrow), ContextCompat.getString(this, R.string.pie_eyebrow));
        setupEmoji(findViewById(R.id.btnSkull), ContextCompat.getString(this, R.string.pie_skull));
        setupEmoji(findViewById(R.id.btnDuck), ContextCompat.getString(this, R.string.pie_duck));
        setupEmoji(findViewById(R.id.btnSideEyes), ContextCompat.getString(this, R.string.pie_side_eyes));
        setupEmoji(findViewById(R.id.btnHundred), ContextCompat.getString(this, R.string.pie_hundred));
        setupEmoji(findViewById(R.id.btnIce), ContextCompat.getString(this, R.string.pie_ice));
        setupEmoji(findViewById(R.id.btnSalute), ContextCompat.getString(this, R.string.pie_salute));
        setupEmoji(findViewById(R.id.btnItalianHandGesture), ContextCompat.getString(this, R.string.pie_italian_hand_gesture));

        updateDayTitle();

        Button btnPrev = findViewById(R.id.btnPrevDayDate);
        Button btnNext = findViewById(R.id.btnNextDayDate);

        btnPrev.setOnClickListener(v -> {
            currentDay.add(Calendar.DAY_OF_MONTH, -1);
            updateDayTitle();
            loadLogsForDay();
        });

        btnNext.setOnClickListener(v -> {
            currentDay.add(Calendar.DAY_OF_MONTH, 1);
            updateDayTitle();
            loadLogsForDay();
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
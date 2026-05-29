package com.example.starframe;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Random;

public class AdminReportsActivity extends AppCompatActivity {

    private TextView tvTotalUsers, tvLiveClock;
    private BarChart barChart;
    private Handler handler = new Handler(Looper.getMainLooper());
    private int currentUsers = 15248;
    private Random random = new Random();
    private ArrayList<BarEntry> entries = new ArrayList<>();
    private int timeStep = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_reports);

        initializeViews();
        setupChart();
        startLiveUpdates();
    }

    private void initializeViews() {
        ImageButton backButton = findViewById(R.id.back_button);
        tvTotalUsers = findViewById(R.id.tv_total_users_count);
        tvLiveClock = findViewById(R.id.tv_live_clock);
        barChart = findViewById(R.id.barChart);

        backButton.setOnClickListener(v -> onBackPressed());

        // AI Assistant Button
        findViewById(R.id.btn_ai_assistant).setOnClickListener(v -> 
            startActivity(new Intent(this, AiAssistantActivity.class)));

        // Navigation
        findViewById(R.id.nav_home).setOnClickListener(v -> 
            startActivity(new Intent(this, AdminDashboardActivity.class)));
        findViewById(R.id.nav_users).setOnClickListener(v -> 
            startActivity(new Intent(this, AdminUserManagementActivity.class)));
        findViewById(R.id.nav_settings).setOnClickListener(v -> 
            startActivity(new Intent(this, AdminSettingsActivity.class)));
    }

    private void setupChart() {
        barChart.getDescription().setEnabled(false);
        barChart.setDrawGridBackground(false);
        barChart.setDrawBarShadow(false);
        barChart.getLegend().setEnabled(false);

        XAxis xAxis = barChart.getXAxis();
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setDrawGridLines(false);
        xAxis.setGranularity(1f);
        xAxis.setTextColor(Color.parseColor("#94A3B8")); // Slate gray for readability

        barChart.getAxisLeft().setDrawGridLines(true);
        barChart.getAxisLeft().setGridColor(Color.parseColor("#1AFFFFFF"));
        barChart.getAxisLeft().setTextColor(Color.parseColor("#94A3B8"));
        barChart.getAxisRight().setEnabled(false);

        // Initial Data
        for (int i = 0; i < 10; i++) {
            entries.add(new BarEntry(i, 100 + random.nextInt(500)));
            timeStep = i;
        }

        updateChartData();
    }

    private void updateChartData() {
        BarDataSet dataSet = new BarDataSet(entries, "Revenue");
        dataSet.setColor(Color.parseColor("#EF4444")); // Vibrant Red
        dataSet.setDrawValues(false);

        BarData data = new BarData(dataSet);
        data.setBarWidth(0.6f);
        barChart.setData(data);
        barChart.invalidate();
    }

    private void startLiveUpdates() {
        handler.post(new Runnable() {
            @Override
            public void run() {
                // Update Clock
                String currentTime = new SimpleDateFormat("MMM dd, hh:mm a", Locale.getDefault()).format(new Date());
                tvLiveClock.setText(currentTime + " • Live Metrics");

                // Simulate live user growth
                if (random.nextInt(10) > 6) { 
                    int increment = random.nextInt(3);
                    currentUsers += increment;
                    tvTotalUsers.setText(String.format(Locale.US, "%,d", currentUsers));

                    // Add to Graph
                    timeStep++;
                    entries.add(new BarEntry(timeStep, 100 + random.nextInt(800))); 
                    if (entries.size() > 12) {
                        entries.remove(0);
                        for(int i=0; i<entries.size(); i++){
                            entries.get(i).setX(i);
                        }
                        timeStep = entries.size() - 1;
                    }
                    updateChartData();
                }

                handler.postDelayed(this, 2000);
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacksAndMessages(null);
    }
}

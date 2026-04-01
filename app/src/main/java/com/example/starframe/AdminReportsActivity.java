package com.example.starframe;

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
import com.github.mikephil.charting.formatter.ValueFormatter;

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

        ImageButton backButton = findViewById(R.id.back_button);
        tvTotalUsers = findViewById(R.id.tv_total_users_count);
        tvLiveClock = findViewById(R.id.tv_live_clock);
        barChart = findViewById(R.id.barChart);

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        setupChart();
        startLiveUpdates();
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
        xAxis.setTextColor(Color.GRAY);

        barChart.getAxisLeft().setDrawGridLines(false);
        barChart.getAxisLeft().setTextColor(Color.GRAY);
        barChart.getAxisRight().setEnabled(false);

        // Initial Data
        for (int i = 0; i < 10; i++) {
            entries.add(new BarEntry(i, 100 + random.nextInt(500)));
            timeStep = i;
        }

        updateChartData();
    }

    private void updateChartData() {
        BarDataSet dataSet = new BarDataSet(entries, "Users");
        dataSet.setColor(ContextCompat.getColor(this, R.color.starframe_blue));
        dataSet.setDrawValues(false);

        BarData data = new BarData(dataSet);
        data.setBarWidth(0.7f);
        barChart.setData(data);
        barChart.invalidate();
    }

    private void startLiveUpdates() {
        handler.post(new Runnable() {
            @Override
            public void run() {
                // Update Clock
                String currentTime = new SimpleDateFormat("MMM dd, hh:mm:ss a", Locale.getDefault()).format(new Date());
                tvLiveClock.setText(currentTime + " IST • Live Data");

                // Simulate live user growth
                if (random.nextInt(10) > 7) { 
                    int increment = random.nextInt(3);
                    currentUsers += increment;
                    tvTotalUsers.setText(String.format(Locale.US, "%,d", currentUsers));

                    // Add to Graph
                    timeStep++;
                    entries.add(new BarEntry(timeStep, currentUsers / 10)); // Scaled for graph
                    if (entries.size() > 20) {
                        entries.remove(0); // Keep last 20 points
                        // Re-index entries for smooth scrolling effect
                        for(int i=0; i<entries.size(); i++){
                            entries.get(i).setX(i);
                        }
                        timeStep = entries.size() - 1;
                    }
                    updateChartData();
                }

                handler.postDelayed(this, 1000);
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacksAndMessages(null);
    }
}

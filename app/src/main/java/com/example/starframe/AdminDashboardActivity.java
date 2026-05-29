package com.example.starframe;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.card.MaterialCardView;

public class AdminDashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        // Management Cards
        MaterialCardView cardIssues = findViewById(R.id.card_user_issues);
        MaterialCardView cardUsers = findViewById(R.id.card_user_management);
        MaterialCardView cardFeatured = findViewById(R.id.card_featured_content);
        MaterialCardView cardReports = findViewById(R.id.card_reports);

        // Stats TextViews
        TextView tvTotalUsers = findViewById(R.id.tv_total_users);
        TextView tvAvgRating = findViewById(R.id.tv_avg_rating);
        TextView tvActiveSubs = findViewById(R.id.tv_active_subs);
        TextView tvRevenue = findViewById(R.id.tv_revenue);
        android.view.View btnNotifications = findViewById(R.id.btn_notifications);
        android.view.View btnProfile = findViewById(R.id.btn_profile);

        btnNotifications.setOnClickListener(v -> {
            Toast.makeText(this, "Push Notification Center coming soon!", Toast.LENGTH_SHORT).show();
        });

        btnProfile.setOnClickListener(v -> {
            startActivity(new Intent(AdminDashboardActivity.this, AdminProfileActivity.class));
        });

        // Set Dummy Data for Marvel Dashboard
        tvTotalUsers.setText("1,540");
        tvRevenue.setText("₹45.2k");
        tvAvgRating.setText("98%"); // Used for Satisfaction
        tvActiveSubs.setText("100%"); // Used for Uptime

        cardIssues.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Now navigates to Admin Review (used as placeholder for issues)
                startActivity(new Intent(AdminDashboardActivity.this, AdminReviewActivity.class));
            }
        });

        cardUsers.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(AdminDashboardActivity.this, AdminUserManagementActivity.class));
            }
        });

        cardFeatured.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Now navigates to the new Featured Content screen
                startActivity(new Intent(AdminDashboardActivity.this, AdminFeaturedContentActivity.class));
            }
        });

        cardReports.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate to Reports & Analytics screen
                startActivity(new Intent(AdminDashboardActivity.this, AdminReportsActivity.class));
            }
        });

        // AI Assistant Button
        findViewById(R.id.btn_ai_assistant).setOnClickListener(v -> 
            startActivity(new Intent(AdminDashboardActivity.this, AiAssistantActivity.class)));

        // Navigation
        findViewById(R.id.nav_users).setOnClickListener(v -> 
            startActivity(new Intent(this, AdminUserManagementActivity.class)));
        findViewById(R.id.nav_reports).setOnClickListener(v -> 
            startActivity(new Intent(this, AdminReportsActivity.class)));
        findViewById(R.id.nav_settings).setOnClickListener(v -> 
            startActivity(new Intent(this, AdminSettingsActivity.class)));
    }
}

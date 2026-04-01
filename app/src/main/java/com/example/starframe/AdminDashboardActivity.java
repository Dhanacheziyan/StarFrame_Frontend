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
        TextView tvTotalUploads = findViewById(R.id.tv_total_uploads);
        TextView tvAvgRating = findViewById(R.id.tv_avg_rating);
        TextView tvActiveSubs = findViewById(R.id.tv_active_subs);

        // For now, setting some "Live" feel dummy data
        // When you connect database, you will fetch real values here.
        tvTotalUsers.setText("1,540");
        tvTotalUploads.setText("5,280");
        tvAvgRating.setText("4.8");
        tvActiveSubs.setText("920");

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
    }
}

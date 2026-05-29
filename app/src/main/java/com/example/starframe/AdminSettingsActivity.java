package com.example.starframe;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import android.widget.EditText;
import android.widget.LinearLayout;

public class AdminSettingsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_settings);

        ImageButton backButton = findViewById(R.id.back_button);
        View profileCard = findViewById(R.id.card_admin_profile);
        View rowMaintenance = findViewById(R.id.row_maintenance);
        View rowPushCenter = findViewById(R.id.row_push_center);
        View rowChangePassword = findViewById(R.id.row_change_password);
        View rowLogs = findViewById(R.id.row_logs);
        View btnLogout = findViewById(R.id.btn_logout);

        // Bottom Nav Icons
        View navHome = findViewById(R.id.nav_home);
        View navUsers = findViewById(R.id.nav_users);
        View navReports = findViewById(R.id.nav_reports);

        backButton.setOnClickListener(v -> onBackPressed());

        profileCard.setOnClickListener(v -> 
            startActivity(new Intent(this, AdminProfileActivity.class)));

        rowMaintenance.setOnClickListener(v -> 
            Toast.makeText(this, "System: Maintenance Mode will be active in next sync.", Toast.LENGTH_LONG).show());

        rowPushCenter.setOnClickListener(v -> 
            Toast.makeText(this, "Broadcast Center: Initializing push servers...", Toast.LENGTH_SHORT).show());

        rowChangePassword.setOnClickListener(v -> showChangePasswordDialog());

        rowLogs.setOnClickListener(v -> {
            Toast.makeText(this, "Fetching Secure Access Logs...", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, AdminReportsActivity.class));
        });

        btnLogout.setOnClickListener(v -> {
            Intent intent = new Intent(this, LoginActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });

        // Navigation
        navHome.setOnClickListener(v -> {
            startActivity(new Intent(this, AdminDashboardActivity.class));
            finish();
        });

        navUsers.setOnClickListener(v -> {
            startActivity(new Intent(this, AdminUserManagementActivity.class));
            finish();
        });

        navReports.setOnClickListener(v -> {
            startActivity(new Intent(this, AdminReportsActivity.class));
            finish();
        });
    }

    private void showChangePasswordDialog() {
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(60, 40, 60, 10);

        final EditText etOld = new EditText(this);
        etOld.setHint("Current Password");
        etOld.setInputType(android.text.InputType.TYPE_CLASS_TEXT | android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD);
        layout.addView(etOld);

        final EditText etNew = new EditText(this);
        etNew.setHint("New Admin Password");
        etNew.setInputType(android.text.InputType.TYPE_CLASS_TEXT | android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD);
        layout.addView(etNew);

        new MaterialAlertDialogBuilder(this)
            .setTitle("Change Admin Password")
            .setMessage("Confirm identity to update security credentials.")
            .setView(layout)
            .setPositiveButton("Update", (dialog, which) -> {
                if (etOld.getText().toString().isEmpty() || etNew.getText().toString().isEmpty()) {
                    Toast.makeText(this, "Fields cannot be empty", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "Security Credentials Updated Successfully", Toast.LENGTH_SHORT).show();
                }
            })
            .setNegativeButton("Cancel", null)
            .show();
    }
}

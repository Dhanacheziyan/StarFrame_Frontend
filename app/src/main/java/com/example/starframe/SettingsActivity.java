package com.example.starframe;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.SwitchCompat;
import com.google.android.material.bottomsheet.BottomSheetDialog;

public class SettingsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Immersive Mode
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN);
        getWindow().setStatusBarColor(android.graphics.Color.TRANSPARENT);

        setContentView(R.layout.activity_settings);

        // Initialize UI Elements
        ImageButton backButton = findViewById(R.id.back_button);
        View rowProfile = findViewById(R.id.row_profile);
        View rowPrivacy = findViewById(R.id.row_privacy);
        View rowSubscription = findViewById(R.id.row_subscription);
        View rowHelp = findViewById(R.id.row_help);
        View rowAbout = findViewById(R.id.row_about);
        SwitchCompat switchNotifications = findViewById(R.id.switch_notifications);
        TextView logoutButton = findViewById(R.id.logout_button);

        // --- Interaction Logic ---

        if (backButton != null) {
            backButton.setOnClickListener(v -> onBackPressed());
        }

        if (rowProfile != null) {
            rowProfile.setOnClickListener(v -> startActivity(new Intent(this, ProfileSettingsActivity.class)));
        }

        if (rowPrivacy != null) {
            rowPrivacy.setOnClickListener(v -> showPrivacySecurityDialog());
        }

        if (rowSubscription != null) {
            rowSubscription.setOnClickListener(v -> startActivity(new Intent(this, SubscriptionActivity.class)));
        }

        if (rowHelp != null) {
            rowHelp.setOnClickListener(v -> startActivity(new Intent(this, HelpSupportActivity.class)));
        }

        if (rowAbout != null) {
            rowAbout.setOnClickListener(v -> startActivity(new Intent(this, AboutActivity.class)));
        }

        // --- Functional Notifications Setting ---
        if (switchNotifications != null) {
            boolean isEnabled = getSharedPreferences("starframe_prefs", MODE_PRIVATE).getBoolean("notifications_enabled", true);
            switchNotifications.setChecked(isEnabled);

            switchNotifications.setOnCheckedChangeListener((buttonView, isChecked) -> {
                getSharedPreferences("starframe_prefs", MODE_PRIVATE)
                    .edit()
                    .putBoolean("notifications_enabled", isChecked)
                    .apply();
                if (isChecked) {
                    Toast.makeText(this, "Notifications Enabled", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "Notifications Disabled", Toast.LENGTH_SHORT).show();
                }
            });
        }

        if (logoutButton != null) {
            logoutButton.setOnClickListener(v -> {
                Intent intent = new Intent(this, LoginActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            });
        }
    }

    private void showPrivacySecurityDialog() {
        BottomSheetDialog dialog = new BottomSheetDialog(this, R.style.BottomSheetDialogTheme);
        View view = getLayoutInflater().inflate(R.layout.dialog_privacy_security, null);
        
        SwitchCompat switchPrivate = view.findViewById(R.id.switch_dialog_private);
        SwitchCompat switchLoginProtect = view.findViewById(R.id.switch_dialog_login_protect);
        com.google.android.material.button.MaterialButton btnSave = view.findViewById(R.id.btn_privacy_save);

        android.content.SharedPreferences prefs = getSharedPreferences("StarFramePrefs", MODE_PRIVATE);
        
        // Load initial states
        boolean isPrivate = prefs.getBoolean("is_private_account", false);
        boolean isLoginProtect = prefs.getBoolean("is_login_protect", true);

        if (switchPrivate != null) {
            switchPrivate.setChecked(isPrivate);
        }
        if (switchLoginProtect != null) {
            switchLoginProtect.setChecked(isLoginProtect);
        }

        if (btnSave != null) {
            btnSave.setOnClickListener(v -> {
                boolean newPrivate = switchPrivate != null && switchPrivate.isChecked();
                boolean newLoginProtect = switchLoginProtect != null && switchLoginProtect.isChecked();

                prefs.edit()
                    .putBoolean("is_private_account", newPrivate)
                    .putBoolean("is_login_protect", newLoginProtect)
                    .apply();

                Toast.makeText(this, "Privacy & Security changes applied!", Toast.LENGTH_SHORT).show();
                dialog.dismiss();
            });
        }

        dialog.setContentView(view);
        dialog.show();
    }
}

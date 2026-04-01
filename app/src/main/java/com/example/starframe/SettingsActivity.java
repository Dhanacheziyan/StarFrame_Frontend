package com.example.starframe;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import com.google.android.material.button.MaterialButton;

public class SettingsActivity extends AppCompatActivity {

    private boolean isPasswordPanelExpanded = false;
    private boolean isSubscriptionPanelExpanded = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        ImageButton backButton = findViewById(R.id.back_button);
        LinearLayout rowEditProfile = findViewById(R.id.row_edit_profile);
        
        // Change Password logic
        LinearLayout rowChangePassword = findViewById(R.id.row_change_password);
        LinearLayout passwordPanel = findViewById(R.id.password_panel);
        ImageView passwordArrow = findViewById(R.id.password_arrow);
        EditText etOldPassword = findViewById(R.id.et_old_password);
        EditText etNewPassword = findViewById(R.id.et_new_password);
        MaterialButton btnUpdatePassword = findViewById(R.id.btn_update_password);

        // Subscription logic
        LinearLayout rowSubscription = findViewById(R.id.row_subscription);
        LinearLayout subscriptionPanel = findViewById(R.id.subscription_panel);
        ImageView subscriptionArrow = findViewById(R.id.subscription_arrow);
        MaterialButton btnUpgradeSubscription = findViewById(R.id.btn_upgrade_subscription);

        // Help and About
        LinearLayout rowHelp = findViewById(R.id.row_help);
        LinearLayout rowAbout = findViewById(R.id.row_about);
        AppCompatButton logoutButton = findViewById(R.id.logout_button);

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        rowEditProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(SettingsActivity.this, EditProfileActivity.class));
            }
        });

        rowChangePassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                isPasswordPanelExpanded = !isPasswordPanelExpanded;
                if (isPasswordPanelExpanded) {
                    passwordPanel.setVisibility(View.VISIBLE);
                    passwordArrow.setRotation(90); // Point down
                } else {
                    passwordPanel.setVisibility(View.GONE);
                    passwordArrow.setRotation(180); // Point left/back
                }
            }
        });

        btnUpdatePassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String oldPass = etOldPassword.getText().toString();
                String newPass = etNewPassword.getText().toString();
                
                if (oldPass.isEmpty() || newPass.isEmpty()) {
                    Toast.makeText(SettingsActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(SettingsActivity.this, "Password updated successfully!", Toast.LENGTH_SHORT).show();
                    etOldPassword.setText("");
                    etNewPassword.setText("");
                    passwordPanel.setVisibility(View.GONE);
                    passwordArrow.setRotation(180);
                    isPasswordPanelExpanded = false;
                }
            }
        });

        rowSubscription.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                isSubscriptionPanelExpanded = !isSubscriptionPanelExpanded;
                if (isSubscriptionPanelExpanded) {
                    subscriptionPanel.setVisibility(View.VISIBLE);
                    subscriptionArrow.setRotation(90);
                } else {
                    subscriptionPanel.setVisibility(View.GONE);
                    subscriptionArrow.setRotation(180);
                }
            }
        });

        btnUpgradeSubscription.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(SettingsActivity.this, SubscriptionActivity.class));
            }
        });

        rowHelp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(SettingsActivity.this, HelpSupportActivity.class));
            }
        });

        rowAbout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(SettingsActivity.this, AboutActivity.class));
            }
        });

        logoutButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SettingsActivity.this, LoginActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            }
        });
    }
}

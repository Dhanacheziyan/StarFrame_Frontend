package com.example.starframe;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

public class AdminLoginActivity extends AppCompatActivity {

    private EditText emailInput;
    private EditText passwordInput;
    private AppCompatButton loginButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_login);

        emailInput = findViewById(R.id.admin_email_input);
        passwordInput = findViewById(R.id.admin_password_input);
        loginButton = findViewById(R.id.admin_login_button);

        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // For now, move to the next screen directly
                startActivity(new Intent(AdminLoginActivity.this, AdminDashboardActivity.class));
                finish();
                
                /* 
                // Future Implementation:
                String email = emailInput.getText().toString().trim();
                String password = passwordInput.getText().toString().trim();

                if (email.isEmpty() || password.isEmpty()) {
                    Toast.makeText(AdminLoginActivity.this, "Please enter all fields", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (email.equals("admin@starframe.com") && password.equals("admin123")) {
                    startActivity(new Intent(AdminLoginActivity.this, AdminDashboardActivity.class));
                    finish();
                } else {
                    Toast.makeText(AdminLoginActivity.this, "Invalid Admin Credentials", Toast.LENGTH_SHORT).show();
                }
                */
            }
        });
    }
}

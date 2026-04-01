package com.example.starframe;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class EmailVerificationActivity extends AppCompatActivity {

    private TextView timerText;
    private TextView resendEmail;
    private CountDownTimer countDownTimer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_email_verification);

        Button goToLogin = findViewById(R.id.go_to_login_button);
        timerText = findViewById(R.id.timer_text);
        resendEmail = findViewById(R.id.resend_verification);

        startTimer();

        goToLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(EmailVerificationActivity.this, LoginActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
            }
        });

        resendEmail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Logic to resend verification email
                Toast.makeText(EmailVerificationActivity.this, "Verification email resent!", Toast.LENGTH_SHORT).show();
                resendEmail.setVisibility(View.GONE);
                timerText.setVisibility(View.VISIBLE);
                startTimer();
            }
        });
    }

    private void startTimer() {
        countDownTimer = new CountDownTimer(30000, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timerText.setText("Resend in " + (millisUntilFinished / 1000) + "s");
            }

            @Override
            public void onFinish() {
                timerText.setVisibility(View.GONE);
                resendEmail.setVisibility(View.VISIBLE);
                resendEmail.setTextColor(getResources().getColor(R.color.elegant_red));
            }
        }.start();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }
}
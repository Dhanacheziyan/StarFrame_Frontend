package com.example.starframe;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class SubscriptionActivity extends AppCompatActivity {

    private static final int UPI_PAYMENT_REQUEST_CODE = 123;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_subscription);

        sessionManager = new SessionManager(this);
        ImageButton backButton = findViewById(R.id.back_button);
        Button subscribeButton = findViewById(R.id.subscribe_button);
        TextView messageText = findViewById(R.id.subscription_message);

        String customMessage = getIntent().getStringExtra("subscription_reason");
        if (customMessage != null) {
            messageText.setText(customMessage);
        }

        backButton.setOnClickListener(v -> onBackPressed());

        subscribeButton.setOnClickListener(v -> {
            payUsingUpi("100.00", "asskrvsdhana1215@oksbi", "Dhanacheziyan", "StarFrame Monthly Subscription");
        });
    }

    private void payUsingUpi(String amount, String upiId, String name, String note) {
        Uri uri = Uri.parse("upi://pay").buildUpon()
                .appendQueryParameter("pa", upiId)
                .appendQueryParameter("pn", name)
                .appendQueryParameter("tn", note)
                .appendQueryParameter("am", amount)
                .appendQueryParameter("cu", "INR")
                .build();

        Intent upiPayIntent = new Intent(Intent.ACTION_VIEW);
        upiPayIntent.setData(uri);

        Intent chooser = Intent.createChooser(upiPayIntent, "Pay with any UPI App");

        if (null != chooser.resolveActivity(getPackageManager())) {
            startActivityForResult(chooser, UPI_PAYMENT_REQUEST_CODE);
        } else {
            Toast.makeText(this, "No UPI app found. Please install GPay or PhonePe to continue.", Toast.LENGTH_LONG).show();
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == UPI_PAYMENT_REQUEST_CODE) {
            if (data != null) {
                String response = data.getStringExtra("response");
                handleUpiResponse(response);
            } else {
                Toast.makeText(this, "Payment cancelled.", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void handleUpiResponse(String data) {
        if (data == null) return;

        String status = "";
        String[] responseArray = data.split("&");
        for (String s : responseArray) {
            String[] equalArray = s.split("=");
            if (equalArray.length >= 2) {
                if (equalArray[0].equalsIgnoreCase("Status")) {
                    status = equalArray[1].toLowerCase();
                }
            }
        }

        if (status.equals("success") || status.equals("submitted") || status.equals("pending")) {
            // SAVE SUBSCRIPTION STATUS
            sessionManager.setSubscriptionStatus(true);
            
            Toast.makeText(this, "Payment Successful!", Toast.LENGTH_SHORT).show();
            navigateToSuccess();
        } else {
            Toast.makeText(this, "Payment Failed. Please try again.", Toast.LENGTH_SHORT).show();
        }
    }

    private void navigateToSuccess() {
        Intent intent = new Intent(SubscriptionActivity.this, SubscriptionSuccessActivity.class);
        startActivity(intent);
        finish();
    }
}

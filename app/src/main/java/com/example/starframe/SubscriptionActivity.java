package com.example.starframe;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import com.google.android.material.card.MaterialCardView;

public class SubscriptionActivity extends AppCompatActivity {

    private static final int UPI_PAYMENT_REQUEST_CODE = 123;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Transparent Status Bar for Immersive Design
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN);
        getWindow().setStatusBarColor(android.graphics.Color.TRANSPARENT);

        setContentView(R.layout.activity_subscription);

        sessionManager = new SessionManager(this);
        ImageButton backButton = findViewById(R.id.back_button);

        // Cards
        MaterialCardView cardMonthly = findViewById(R.id.card_monthly);
        MaterialCardView cardQuarterly = findViewById(R.id.card_quarterly);
        MaterialCardView cardSemiAnnual = findViewById(R.id.card_semiannual);
        MaterialCardView cardAnnual = findViewById(R.id.card_annual);
        MaterialCardView cardLifetime = findViewById(R.id.card_lifetime);

        // Buttons
        AppCompatButton btnMonthly = findViewById(R.id.btn_plan_monthly);
        AppCompatButton btnQuarterly = findViewById(R.id.btn_plan_quarterly);
        AppCompatButton btnSemiAnnual = findViewById(R.id.btn_plan_semiannual);
        AppCompatButton btnAnnual = findViewById(R.id.btn_plan_annual);
        AppCompatButton btnLifetime = findViewById(R.id.btn_plan_lifetime);

        if (backButton != null) {
            backButton.setOnClickListener(v -> onBackPressed());
        }

        // Card clicks to show specific details
        if (cardMonthly != null) {
            cardMonthly.setOnClickListener(v -> showPlanDetails(
                    "Monthly Basic", "₹100 / Month", "30 Days", 
                    "Standard entry-level access for creators.", "100.00",
                    "Upload up to 5 cinematic works",
                    "Full access to learning videos",
                    "Standard community visibility"
            ));
        }

        if (cardQuarterly != null) {
            cardQuarterly.setOnClickListener(v -> showPlanDetails(
                    "Quarterly Pro", "₹250 / 3 Months", "90 Days", 
                    "Perfect for finishing your first project.", "250.00",
                    "Upload up to 15 cinematic works",
                    "Access to all videos & quizzes",
                    "Featured in 'New Talents' section"
            ));
        }

        if (cardSemiAnnual != null) {
            cardSemiAnnual.setOnClickListener(v -> showPlanDetails(
                    "Semi-Annual Elite", "₹450 / 6 Months", "180 Days", 
                    "Designed for consistent industry growth.", "450.00",
                    "Upload up to 50 cinematic works",
                    "Priority listing in talent search",
                    "Access to premium industry insights"
            ));
        }

        if (cardAnnual != null) {
            cardAnnual.setOnClickListener(v -> showPlanDetails(
                    "Annual Cinema Master", "₹800 / Year", "365 Days", 
                    "The ultimate toolkit for professionals.", "800.00",
                    "Unlimited work uploads forever",
                    "Direct contact with industry experts",
                    "Verified 'Master' badge on profile"
            ));
        }

        if (cardLifetime != null) {
            cardLifetime.setOnClickListener(v -> showPlanDetails(
                    "2-Year Cinema Legend", "₹2500 / 2 Years", "730 Days", 
                    "A massive investment in your professional future.", "2500.00",
                    "Total access to all tools for 2 years",
                    "Priority support for your portfolio",
                    "Exclusive industry invitations"
            ));
        }

        // Direct button clicks for payment
        if (btnMonthly != null) btnMonthly.setOnClickListener(v -> startPayment("100.00", "Monthly Plan"));
        if (btnQuarterly != null) btnQuarterly.setOnClickListener(v -> startPayment("250.00", "Quarterly Plan"));
        if (btnSemiAnnual != null) btnSemiAnnual.setOnClickListener(v -> startPayment("450.00", "Semi-Annual Plan"));
        if (btnAnnual != null) btnAnnual.setOnClickListener(v -> startPayment("800.00", "Annual Plan"));
        if (btnLifetime != null) btnLifetime.setOnClickListener(v -> startPayment("2500.00", "2-Year Plan"));
    }

    private void showPlanDetails(String title, String price, String duration, String desc, String numericAmount, 
                                 String b1, String b2, String b3) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_plan_details, null);
        
        TextView tvTitle = view.findViewById(R.id.detail_title);
        TextView tvPrice = view.findViewById(R.id.detail_price);
        TextView tvDuration = view.findViewById(R.id.detail_duration);
        TextView tvDesc = view.findViewById(R.id.detail_desc);
        
        TextView tvB1 = view.findViewById(R.id.benefit1);
        TextView tvB2 = view.findViewById(R.id.benefit2);
        TextView tvB3 = view.findViewById(R.id.benefit3);
        
        AppCompatButton btnSubscribe = view.findViewById(R.id.btn_subscribe_dialog);
        TextView btnNotNow = view.findViewById(R.id.btn_close_dialog);

        if (tvTitle != null) tvTitle.setText(title);
        if (tvPrice != null) tvPrice.setText(price);
        if (tvDuration != null) tvDuration.setText("Validity: " + duration);
        if (tvDesc != null) tvDesc.setText(desc);
        if (tvB1 != null) tvB1.setText(b1);
        if (tvB2 != null) tvB2.setText(b2);
        if (tvB3 != null) tvB3.setText(b3);

        builder.setView(view);
        AlertDialog dialog = builder.create();
        if (dialog.getWindow() != null) dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        
        if (btnSubscribe != null) {
            btnSubscribe.setOnClickListener(v -> {
                dialog.dismiss();
                startPayment(numericAmount, title);
            });
        }

        if (btnNotNow != null) btnNotNow.setOnClickListener(v -> dialog.dismiss());

        dialog.show();
    }

    private void startPayment(String amount, String note) {
        payUsingUpi(amount, "asskrvsdhana1215@oksbi", "Dhanacheziyan", note);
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

        try {
            startActivityForResult(chooser, UPI_PAYMENT_REQUEST_CODE);
        } catch (Exception e) {
            Toast.makeText(this, "No UPI app found on this device.", Toast.LENGTH_LONG).show();
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == UPI_PAYMENT_REQUEST_CODE) {
            if (data != null) {
                handleUpiResponse(data.getStringExtra("response"));
            }
        }
    }

    private void handleUpiResponse(String data) {
        if (data == null) return;
        if (data.toLowerCase().contains("success")) {
            sessionManager.setSubscriptionStatus(true);
            startActivity(new Intent(this, SubscriptionSuccessActivity.class));
            finish();
        } else {
            Toast.makeText(this, "Payment Failed. Please try again.", Toast.LENGTH_SHORT).show();
        }
    }
}

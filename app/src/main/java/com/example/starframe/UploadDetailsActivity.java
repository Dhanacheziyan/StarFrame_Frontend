package com.example.starframe;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.tabs.TabLayout;

public class UploadDetailsActivity extends AppCompatActivity {

    private ImageView uploadPreview;
    private MaterialCardView previewContainer;
    private ActivityResultLauncher<String> mGetContent;
    private String selectedType = "Video";
    
    // Static counter for demonstration purposes (simulating database/storage count)
    private static int uploadCount = 0;
    private static final int FREE_LIMIT = 4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_upload_details);

        // UI Elements
        ImageButton backButton = findViewById(R.id.back_button);
        TabLayout typeTabs = findViewById(R.id.upload_type_tabs);
        MaterialCardView uploadMediaCard = findViewById(R.id.upload_media_card);
        uploadPreview = findViewById(R.id.upload_preview);
        previewContainer = findViewById(R.id.preview_container);
        EditText titleInput = findViewById(R.id.upload_title_input);
        EditText descInput = findViewById(R.id.upload_desc_input);
        AppCompatButton publishButton = findViewById(R.id.publish_button);

        // Initialize ActivityResultLauncher for Gallery
        mGetContent = registerForActivityResult(new ActivityResultContracts.GetContent(),
                uri -> {
                    if (uri != null) {
                        previewContainer.setVisibility(View.VISIBLE);
                        uploadPreview.setImageURI(uri);
                        Toast.makeText(this, "Media Selected", Toast.LENGTH_SHORT).show();
                    }
                });

        // Back Button
        backButton.setOnClickListener(v -> onBackPressed());

        // Tab selection logic
        typeTabs.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                selectedType = tab.getText().toString();
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {}

            @Override
            public void onTabReselected(TabLayout.Tab tab) {}
        });

        // Upload Media Bar Click
        uploadMediaCard.setOnClickListener(v -> {
            if (uploadCount >= FREE_LIMIT) {
                // Redirect to Subscription page if limit reached
                Intent intent = new Intent(UploadDetailsActivity.this, SubscriptionActivity.class);
                intent.putExtra("subscription_reason", "You have reached the free limit. Subscribe to upload and view more content.");
                startActivity(intent);
            } else {
                // Open Gallery if under limit
                String mimeType = "*/*";
                if (selectedType.equals("Images")) {
                    mimeType = "image/*";
                } else if (selectedType.equals("Video") || selectedType.equals("Shorts")) {
                    mimeType = "video/*";
                }
                mGetContent.launch(mimeType);
            }
        });

        // Publish Button
        publishButton.setOnClickListener(v -> {
            String title = titleInput.getText().toString().trim();
            if (title.isEmpty()) {
                titleInput.setError("Title required");
                return;
            }
            
            // Increment counter on "successful" upload
            uploadCount++;

            // Navigate to Success Screen
            startActivity(new Intent(UploadDetailsActivity.this, UploadSuccessActivity.class));
            finish();
        });
    }
}

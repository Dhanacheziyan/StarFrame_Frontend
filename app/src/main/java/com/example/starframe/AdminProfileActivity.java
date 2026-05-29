package com.example.starframe;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import android.net.Uri;
import android.provider.MediaStore;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.IOException;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import android.widget.ImageView;
import android.widget.GridLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.view.Gravity;
import android.graphics.Color;
import android.graphics.Typeface;

public class AdminProfileActivity extends AppCompatActivity {

    private ImageView ivProfileAvatar;
    private ActivityResultLauncher<Intent> galleryLauncher;
    private ActivityResultLauncher<Intent> cameraLauncher;
    private Uri photoUri;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_profile);

        ivProfileAvatar = findViewById(R.id.iv_profile_avatar);

        // Register Activity Results
        galleryLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
            if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                Uri selectedImage = result.getData().getData();
                if (ivProfileAvatar != null) ivProfileAvatar.setImageURI(selectedImage);
            }
        });

        cameraLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
            if (result.getResultCode() == RESULT_OK) {
                if (ivProfileAvatar != null) ivProfileAvatar.setImageURI(photoUri);
            }
        });

        ImageButton backButton = findViewById(R.id.back_button);
        View avatarContainer = findViewById(R.id.avatar_container);
        
        View btnSave = findViewById(R.id.btn_save_profile);

        // Navigation Icons
        View navHome = findViewById(R.id.nav_home);
        View navUsers = findViewById(R.id.nav_users);
        View navReports = findViewById(R.id.nav_reports);
        View navSettings = findViewById(R.id.nav_settings);

        backButton.setOnClickListener(v -> onBackPressed());

        avatarContainer.setOnClickListener(v -> showAvatarPicker());

        btnSave.setOnClickListener(v -> {
            Toast.makeText(this, "Admin credentials updated successfully!", Toast.LENGTH_SHORT).show();
            finish();
        });

        // Bottom Navigation Logic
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

        navSettings.setOnClickListener(v -> {
            startActivity(new Intent(this, AdminSettingsActivity.class));
            finish();
        });
    }

    private void showAvatarPicker() {
        BottomSheetDialog bottomSheet = new BottomSheetDialog(this);
        LinearLayout pickerLayout = new LinearLayout(this);
        pickerLayout.setOrientation(LinearLayout.VERTICAL);
        pickerLayout.setBackgroundColor(Color.parseColor("#0A0F1E"));
        pickerLayout.setPadding(60, 60, 60, 80);

        TextView title = new TextView(this);
        title.setText("Update Identity");
        title.setTextColor(Color.WHITE);
        title.setTextSize(20);
        title.setPadding(0, 0, 0, 60);
        title.setTypeface(null, Typeface.BOLD);
        pickerLayout.addView(title);

        // Media Options
        LinearLayout mediaOptions = new LinearLayout(this);
        mediaOptions.setOrientation(LinearLayout.HORIZONTAL);
        mediaOptions.setPadding(0, 0, 0, 60);
        
        TextView btnCamera = createOptionButton("Camera", R.drawable.ic_camera);
        btnCamera.setOnClickListener(v -> {
            openCamera();
            bottomSheet.dismiss();
        });
        
        TextView btnGallery = createOptionButton("Gallery", R.drawable.ic_gallery);
        btnGallery.setOnClickListener(v -> {
            openGallery();
            bottomSheet.dismiss();
        });

        mediaOptions.addView(btnCamera);
        mediaOptions.addView(btnGallery);
        pickerLayout.addView(mediaOptions);

        View divider = new View(this);
        divider.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, 1));
        divider.setBackgroundColor(Color.parseColor("#33FFFFFF"));
        pickerLayout.addView(divider);

        TextView subTitle = new TextView(this);
        subTitle.setText("Official Role Avatars");
        subTitle.setTextColor(Color.GRAY);
        subTitle.setTextSize(12);
        subTitle.setPadding(0, 40, 0, 40);
        pickerLayout.addView(subTitle);

        GridLayout grid = new GridLayout(this);
        grid.setColumnCount(4);

        int[] avatars = {R.drawable.ic_person, R.drawable.ic_cinematography_pro, R.drawable.ic_direction, R.drawable.ic_script_pro};
        
        for (int resId : avatars) {
            ImageView img = new ImageView(this);
            img.setLayoutParams(new GridLayout.LayoutParams(GridLayout.spec(GridLayout.UNDEFINED, 1f), GridLayout.spec(GridLayout.UNDEFINED, 1f)));
            img.getLayoutParams().width = (int) (64 * getResources().getDisplayMetrics().density);
            img.getLayoutParams().height = (int) (64 * getResources().getDisplayMetrics().density);
            img.setImageResource(resId);
            img.setPadding(20, 20, 20, 20);
            img.setColorFilter(Color.WHITE);
            img.setBackgroundResource(R.drawable.ai_suggestion_chip);
            
            img.setOnClickListener(v -> {
                if (ivProfileAvatar != null) ivProfileAvatar.setImageResource(resId);
                bottomSheet.dismiss();
            });
            grid.addView(img);
        }

        pickerLayout.addView(grid);
        bottomSheet.setContentView(pickerLayout);
        bottomSheet.show();
    }

    private TextView createOptionButton(String text, int iconRes) {
        TextView tv = new TextView(this);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1);
        tv.setLayoutParams(lp);
        tv.setText(text);
        tv.setTextColor(Color.WHITE);
        tv.setGravity(Gravity.CENTER);
        tv.setCompoundDrawablesWithIntrinsicBounds(0, iconRes, 0, 0);
        tv.setCompoundDrawablePadding(20);
        return tv;
    }

    private void openGallery() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        galleryLauncher.launch(intent);
    }

    private void openCamera() {
        Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        File photoFile = null;
        try {
            photoFile = createImageFile();
        } catch (IOException ex) {
            Toast.makeText(this, "Error creating file", Toast.LENGTH_SHORT).show();
        }
        if (photoFile != null) {
            photoUri = FileProvider.getUriForFile(this, "com.example.starframe.fileprovider", photoFile);
            intent.putExtra(MediaStore.EXTRA_OUTPUT, photoUri);
            cameraLauncher.launch(intent);
        }
    }

    private File createImageFile() throws IOException {
        String imageFileName = "JPEG_" + System.currentTimeMillis() + "_";
        File storageDir = getExternalFilesDir(android.os.Environment.DIRECTORY_PICTURES);
        return File.createTempFile(imageFileName, ".jpg", storageDir);
    }
}

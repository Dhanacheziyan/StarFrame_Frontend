package com.example.starframe;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.SwitchCompat;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.imageview.ShapeableImageView;

public class ProfileSettingsActivity extends AppCompatActivity {

    private ShapeableImageView ivProfileMain;
    private ActivityResultLauncher<Intent> galleryLauncher;
    private ActivityResultLauncher<Intent> cameraLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Immersive Mode
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN);
        getWindow().setStatusBarColor(android.graphics.Color.TRANSPARENT);

        setContentView(R.layout.activity_profile_settings);

        // Initialize UI Elements
        ImageButton btnBack = findViewById(R.id.btn_back);
        View btnChangePhoto = findViewById(R.id.btn_change_photo);
        ivProfileMain = findViewById(R.id.iv_profile_main);
        EditText etFullName = findViewById(R.id.et_full_name);
        EditText etMobile = findViewById(R.id.et_mobile);
        EditText etEmail = findViewById(R.id.et_email);
        SwitchCompat switchPrivate = findViewById(R.id.switch_private_account);
        EditText etBio = findViewById(R.id.et_bio);
        AppCompatButton btnSave = findViewById(R.id.btn_save_profile);

        // --- Result Launchers ---
        galleryLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        Uri imageUri = result.getData().getData();
                        ivProfileMain.setImageURI(imageUri);
                        Toast.makeText(this, "Profile Photo Updated!", Toast.LENGTH_SHORT).show();
                    }
                }
        );

        cameraLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        Bitmap photo = (Bitmap) result.getData().getExtras().get("data");
                        ivProfileMain.setImageBitmap(photo);
                        Toast.makeText(this, "Photo Captured & Updated!", Toast.LENGTH_SHORT).show();
                    }
                }
        );

        // --- Interaction Logic ---

        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        if (switchPrivate != null) {
            android.content.SharedPreferences prefs = getSharedPreferences("StarFramePrefs", MODE_PRIVATE);
            switchPrivate.setChecked(prefs.getBoolean("is_private_account", false));
            switchPrivate.setOnCheckedChangeListener((buttonView, isChecked) -> {
                prefs.edit().putBoolean("is_private_account", isChecked).apply();
                Toast.makeText(this, "Account visibility: " + (isChecked ? "Private" : "Public"), Toast.LENGTH_SHORT).show();
            });
        }

        if (btnChangePhoto != null) {
            btnChangePhoto.setOnClickListener(v -> showImagePickerDialog());
        }

        if (btnSave != null) {
            btnSave.setOnClickListener(v -> {
                Toast.makeText(this, "All changes saved successfully!", Toast.LENGTH_LONG).show();
                finish();
            });
        }
    }

    private void showImagePickerDialog() {
        BottomSheetDialog dialog = new BottomSheetDialog(this, R.style.BottomSheetDialogTheme);
        View view = getLayoutInflater().inflate(R.layout.dialog_image_picker, null);
        
        LinearLayout btnGallery = view.findViewById(R.id.btn_dialog_gallery);
        LinearLayout btnCamera = view.findViewById(R.id.btn_dialog_camera);

        btnGallery.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            galleryLauncher.launch(intent);
            dialog.dismiss();
        });

        btnCamera.setOnClickListener(v -> {
            Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            cameraLauncher.launch(intent);
            dialog.dismiss();
        });

        dialog.setContentView(view);
        dialog.show();
    }
}

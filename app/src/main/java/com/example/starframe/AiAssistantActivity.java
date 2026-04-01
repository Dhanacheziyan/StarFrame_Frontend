package com.example.starframe;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import java.io.InputStream;

public class AiAssistantActivity extends AppCompatActivity {

    private DrawerLayout drawerLayout;
    private ActivityResultLauncher<String> galleryLauncher;
    private ActivityResultLauncher<Void> cameraLauncher;
    private EditText aiInput;
    private ImageButton sendButton;
    private FrameLayout previewContainer;
    private ImageView imagePreview;
    private ImageButton btnRemoveImage;
    private boolean isImageAttached = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ai_assistant);

        // Initialize Views
        drawerLayout = findViewById(R.id.drawer_layout);
        ImageButton backButton = findViewById(R.id.back_button);
        ImageButton menuButton = findViewById(R.id.btn_menu_more);
        ImageButton plusButton = findViewById(R.id.btn_plus_options);
        aiInput = findViewById(R.id.ai_input);
        sendButton = findViewById(R.id.send_button);
        previewContainer = findViewById(R.id.image_preview_container);
        imagePreview = findViewById(R.id.image_preview);
        btnRemoveImage = findViewById(R.id.btn_remove_image);

        // Set initial state
        updateSendButtonState();

        // TextWatcher for real-time button state
        aiInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable s) {
                updateSendButtonState();
            }
        });

        // Gallery Launcher
        galleryLauncher = registerForActivityResult(new ActivityResultContracts.GetContent(),
                uri -> {
                    if (uri != null) {
                        try {
                            InputStream inputStream = getContentResolver().openInputStream(uri);
                            Bitmap bitmap = BitmapFactory.decodeStream(inputStream);
                            imagePreview.setImageBitmap(bitmap);
                            showPreview();
                        } catch (Exception e) {
                            Toast.makeText(this, "Failed to load image", Toast.LENGTH_SHORT).show();
                        }
                    }
                });

        // Camera Launcher
        cameraLauncher = registerForActivityResult(new ActivityResultContracts.TakePicturePreview(),
                bitmap -> {
                    if (bitmap != null) {
                        imagePreview.setImageBitmap(bitmap);
                        showPreview();
                    }
                });

        // Click Listeners
        backButton.setOnClickListener(v -> onBackPressed());
        menuButton.setOnClickListener(this::showMenu);
        plusButton.setOnClickListener(this::showAttachmentMenu);
        btnRemoveImage.setOnClickListener(v -> hidePreview());

        sendButton.setOnClickListener(v -> {
            String text = aiInput.getText().toString().trim();
            if (!text.isEmpty() || isImageAttached) {
                String msg = isImageAttached ? "Message with image sent" : "Message sent";
                Toast.makeText(AiAssistantActivity.this, msg, Toast.LENGTH_SHORT).show();
                aiInput.setText("");
                hidePreview();
            }
        });
    }

    private void showPreview() {
        isImageAttached = true;
        previewContainer.setVisibility(View.VISIBLE);
        updateSendButtonState();
    }

    private void hidePreview() {
        isImageAttached = false;
        imagePreview.setImageDrawable(null);
        previewContainer.setVisibility(View.GONE);
        updateSendButtonState();
    }

    private void updateSendButtonState() {
        boolean hasContent = !aiInput.getText().toString().trim().isEmpty() || isImageAttached;
        sendButton.setEnabled(hasContent);
        
        if (hasContent) {
            sendButton.setAlpha(1.0f);
            sendButton.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(this, R.color.chat_green)));
        } else {
            sendButton.setAlpha(0.4f);
            sendButton.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(this, R.color.muted_crimson)));
        }
    }

    private void showMenu(View v) {
        PopupMenu popup = new PopupMenu(this, v);
        popup.getMenu().add("New Chat");
        popup.getMenu().add("History");
        popup.setOnMenuItemClickListener(item -> {
            if (item.getTitle().equals("New Chat")) {
                aiInput.setText("");
                hidePreview();
                Toast.makeText(this, "Starting New Chat", Toast.LENGTH_SHORT).show();
                return true;
            } else if (item.getTitle().equals("History")) {
                if (drawerLayout != null) drawerLayout.openDrawer(GravityCompat.START);
                return true;
            }
            return false;
        });
        popup.show();
    }

    private void showAttachmentMenu(View v) {
        PopupMenu popup = new PopupMenu(this, v);
        popup.getMenu().add("Camera");
        popup.getMenu().add("Gallery");
        popup.setOnMenuItemClickListener(item -> {
            if (item.getTitle().equals("Camera")) {
                cameraLauncher.launch(null);
                return true;
            } else if (item.getTitle().equals("Gallery")) {
                galleryLauncher.launch("image/*");
                return true;
            }
            return false;
        });
        popup.show();
    }
}

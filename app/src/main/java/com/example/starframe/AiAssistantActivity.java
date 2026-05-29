package com.example.starframe;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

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

    private RecyclerView chatRecycler;
    private AiChatAdapter chatAdapter;
    private List<AiMessage> messageList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ai_assistant);

        // Apply Window Insets
        View header = findViewById(R.id.ai_header);
        View bottomPanel = findViewById(R.id.bottom_panel);
        androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.drawer_layout), (v, insets) -> {
            androidx.core.graphics.Insets statusInsets = insets.getInsets(androidx.core.view.WindowInsetsCompat.Type.statusBars());
            androidx.core.graphics.Insets navInsets = insets.getInsets(androidx.core.view.WindowInsetsCompat.Type.navigationBars());
            androidx.core.graphics.Insets imeInsets = insets.getInsets(androidx.core.view.WindowInsetsCompat.Type.ime());
            header.setPadding(header.getPaddingLeft(), statusInsets.top, header.getPaddingRight(), header.getPaddingBottom());
            int bottomPadding = Math.max(navInsets.bottom, imeInsets.bottom);
            bottomPanel.setPadding(bottomPanel.getPaddingLeft(), bottomPanel.getPaddingTop(), bottomPanel.getPaddingRight(), bottomPadding);
            return insets;
        });

        // Initialize Views
        drawerLayout = findViewById(R.id.drawer_layout);
        aiInput = findViewById(R.id.ai_input);
        sendButton = findViewById(R.id.send_button);
        previewContainer = findViewById(R.id.image_preview_container);
        imagePreview = findViewById(R.id.image_preview);
        btnRemoveImage = findViewById(R.id.btn_remove_image);
        chatRecycler = findViewById(R.id.chat_recycler);

        // Setup Chat RecyclerView
        messageList = new ArrayList<>();
        chatAdapter = new AiChatAdapter(messageList);
        chatRecycler.setLayoutManager(new LinearLayoutManager(this));
        chatRecycler.setAdapter(chatAdapter);

        // Welcome Message
        addMessage("Hello! I'm CineAI, your professional filmmaking assistant. How can I help you today?", false);

        // Suggestion Chips
        findViewById(R.id.chip_filmmaking).setOnClickListener(v -> sendMessage("🎬 Give me some filmmaking tips for beginners!"));
        findViewById(R.id.chip_portfolio).setOnClickListener(v -> sendMessage("✨ How can I improve my cinematic portfolio?"));
        findViewById(R.id.chip_find_talents).setOnClickListener(v -> sendMessage("🔍 Help me find professional cinematographers."));

        // Launchers
        galleryLauncher = registerForActivityResult(new ActivityResultContracts.GetContent(), uri -> {
            if (uri != null) {
                try {
                    InputStream inputStream = getContentResolver().openInputStream(uri);
                    Bitmap bitmap = BitmapFactory.decodeStream(inputStream);
                    imagePreview.setImageBitmap(bitmap);
                    showPreview();
                } catch (Exception e) { Toast.makeText(this, "Failed to load image", Toast.LENGTH_SHORT).show(); }
            }
        });
        cameraLauncher = registerForActivityResult(new ActivityResultContracts.TakePicturePreview(), bitmap -> {
            if (bitmap != null) { imagePreview.setImageBitmap(bitmap); showPreview(); }
        });

        // Click Listeners
        findViewById(R.id.back_button).setOnClickListener(v -> onBackPressed());
        findViewById(R.id.btn_menu_more).setOnClickListener(this::showMenu);
        findViewById(R.id.btn_plus_options).setOnClickListener(this::showAttachmentMenu);
        btnRemoveImage.setOnClickListener(v -> hidePreview());

        sendButton.setOnClickListener(v -> {
            String text = aiInput.getText().toString().trim();
            if (!text.isEmpty() || isImageAttached) {
                sendMessage(text);
                aiInput.setText("");
                hidePreview();
            }
        });

        aiInput.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override public void afterTextChanged(Editable s) { updateSendButtonState(); }
        });
        updateSendButtonState();
    }

    private void sendMessage(String text) {
        if (text.isEmpty() && !isImageAttached) return;
        
        addMessage(text, true);
        
        // Simulate AI Response
        new Handler().postDelayed(() -> {
            String response = getMockAiResponse(text);
            addMessage(response, false);
        }, 1500);
    }

    private void addMessage(String text, boolean isUser) {
        messageList.add(new AiMessage(text, isUser));
        chatAdapter.notifyItemInserted(messageList.size() - 1);
        chatRecycler.smoothScrollToPosition(messageList.size() - 1);
    }

    private String getMockAiResponse(String query) {
        query = query.toLowerCase();
        if (query.contains("tips")) return "For beginners, I recommend focusing on the 'Rule of Thirds' for composition and always using a tripod for stable shots. Would you like to dive deeper into lighting?";
        if (query.contains("portfolio")) return "A great cinematic portfolio should showcase your unique style. I recommend adding a 'Showreel' of your best 60 seconds of work. Let's analyze your current works!";
        if (query.contains("talents")) return "I've found 3 professional cinematographers in your circle who match your style. Would you like to see their portfolios?";
        return "That's an interesting topic! In cinematography, we often say 'Lighting is the language of the soul.' How would you like to explore this further?";
    }

    private void showPreview() { isImageAttached = true; previewContainer.setVisibility(View.VISIBLE); updateSendButtonState(); }
    private void hidePreview() { isImageAttached = false; imagePreview.setImageDrawable(null); previewContainer.setVisibility(View.GONE); updateSendButtonState(); }

    private void updateSendButtonState() {
        boolean hasContent = !aiInput.getText().toString().trim().isEmpty() || isImageAttached;
        sendButton.setEnabled(hasContent);
        sendButton.setAlpha(hasContent ? 1.0f : 0.4f);
        sendButton.setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(this, hasContent ? R.color.chat_green : R.color.muted_crimson)));
    }

    private void showMenu(View v) {
        PopupMenu popup = new PopupMenu(this, v);
        popup.getMenu().add("New Chat");
        popup.getMenu().add("History");
        popup.setOnMenuItemClickListener(item -> {
            if (item.getTitle().equals("New Chat")) {
                messageList.clear();
                chatAdapter.notifyDataSetChanged();
                addMessage("Starting a fresh cinematic session. How can I help?", false);
                return true;
            } else if (item.getTitle().equals("History")) {
                drawerLayout.openDrawer(GravityCompat.START);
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
            if (item.getTitle().equals("Camera")) { cameraLauncher.launch(null); return true; }
            else if (item.getTitle().equals("Gallery")) { galleryLauncher.launch("image/*"); return true; }
            return false;
        });
        popup.show();
    }
}

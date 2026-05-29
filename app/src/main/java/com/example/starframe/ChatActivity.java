package com.example.starframe;

import android.Manifest;
import android.app.AlertDialog;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.ItemTouchHelper;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;

public class ChatActivity extends AppCompatActivity {

    private static final String CHANNEL_ID = "starframe_chat_channel";
    private static final int NOTIFICATION_ID = 1002;
    private static final int PERMISSION_REQUEST_CODE = 2001;
    private static final int PERMISSION_REQUEST_CAMERA = 3004;
    private static final int PERMISSION_REQUEST_GALLERY = 3005;
    private static final int PERMISSION_REQUEST_RECORD_AUDIO = 3006;

    private RecyclerView rvMessages;
    private ChatMessageAdapter adapter;
    private List<ChatMessage> messageList;
    private EditText etInput;
    private ImageButton btnSend;
    private ImageButton btnAttach;
    private View layoutTypingIndicator;
    private TextView tvTypingStatus;
    
    // Voice recording fields
    private ImageButton btnRecordVoice;
    private View layoutRecordingPanel;
    private View layoutTextInput;
    private TextView tvRecordingTimer;
    private TextView btnSendAudio;
    private TextView btnCancelRecording;
    private View viewRecordingDot;
    private Handler recordingHandler;
    private Runnable recordingRunnable;
    private int recordingSeconds = 0;
    private boolean isRecording = false;
    private android.media.MediaRecorder mediaRecorder = null;
    private String audioFilePath = null;

    // Advanced features fields (Reactions & Quote replies)
    private ImageButton btnChatInfo;
    private View layoutReplyPreviewInput;
    private TextView tvReplyInputSender;
    private TextView tvReplyInputText;
    private ImageButton btnCloseReplyInput;
    private ChatMessage activeQuotedMessage = null;
    
    private String friendName;
    private String friendRole;
    private int friendImageRes;
    private boolean isVisible = false;
    private boolean isGroup = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Edge-to-edge styling
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN);
        getWindow().setStatusBarColor(android.graphics.Color.TRANSPARENT);

        setContentView(R.layout.activity_chat);

        // Handle Status Bar and Navigation Bar padding on Spacer and Input Card
        View spacer = findViewById(R.id.status_bar_spacer);
        View inputCard = findViewById(R.id.input_card);
        int padding16 = (int) (16 * getResources().getDisplayMetrics().density);
        int padding8 = (int) (8 * getResources().getDisplayMetrics().density);

        androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.chat_root), (v, insets) -> {
            androidx.core.graphics.Insets statusInsets = insets.getInsets(androidx.core.view.WindowInsetsCompat.Type.statusBars());
            androidx.core.graphics.Insets navInsets = insets.getInsets(androidx.core.view.WindowInsetsCompat.Type.navigationBars());
            androidx.core.graphics.Insets imeInsets = insets.getInsets(androidx.core.view.WindowInsetsCompat.Type.ime());
            
            // Get status bar height (with fallback)
            int statusBarHeight = statusInsets.top;
            if (statusBarHeight == 0) {
                int resourceId = getResources().getIdentifier("status_bar_height", "dimen", "android");
                if (resourceId > 0) {
                    statusBarHeight = getResources().getDimensionPixelSize(resourceId);
                }
            }
            
            // Get navigation bar height
            int navBarHeight = navInsets.bottom;
            if (navBarHeight == 0) {
                int resourceId = getResources().getIdentifier("navigation_bar_height", "dimen", "android");
                if (resourceId > 0) {
                    navBarHeight = getResources().getDimensionPixelSize(resourceId);
                }
            }
            
            // Set the spacer height dynamically to clear the status bar
            if (spacer != null) {
                android.view.ViewGroup.LayoutParams lp = spacer.getLayoutParams();
                if (lp != null) {
                    lp.height = statusBarHeight;
                    spacer.setLayoutParams(lp);
                }
            }
            
            android.view.ViewGroup.MarginLayoutParams lp = (android.view.ViewGroup.MarginLayoutParams) inputCard.getLayoutParams();
            if (lp != null) {
                if (imeInsets.bottom > 0) {
                    // Keyboard is open, push above keyboard
                    lp.bottomMargin = imeInsets.bottom + padding8;
                } else {
                    // Keyboard is closed, push above navigation bar
                    lp.bottomMargin = navBarHeight + padding16;
                }
                inputCard.setLayoutParams(lp);
            }
            return insets;
        });

        // Setup notification channel and permission
        createNotificationChannel();
        checkNotificationPermission();

        // Retrieve Chat Metadata
        isGroup = getIntent().getBooleanExtra("is_group", false);
        friendName = getIntent().getStringExtra("friend_name");
        friendRole = getIntent().getStringExtra("friend_role");
        friendImageRes = getIntent().getIntExtra("friend_image", R.drawable.ic_person);
        boolean isOnline = getIntent().getBooleanExtra("friend_online", true);
        String lastSeen = getIntent().getStringExtra("friend_last_seen");

        if (friendName == null) friendName = isGroup ? "Production Group" : "Creative Partner";
        if (friendRole == null) friendRole = isGroup ? "StarFrame Project Team" : "Co-Creator";

        // Bind UI Views
        ImageButton btnBack = findViewById(R.id.btn_chat_back);
        ShapeableImageView ivProfile = findViewById(R.id.iv_chat_profile);
        TextView tvName = findViewById(R.id.tv_chat_name);
        TextView tvRole = findViewById(R.id.tv_chat_role);
        TextView tvChatBadge = findViewById(R.id.tv_chat_badge);
        
        rvMessages = findViewById(R.id.rv_chat_messages);
        etInput = findViewById(R.id.et_message_input);
        btnSend = findViewById(R.id.btn_send_message);
        btnAttach = findViewById(R.id.btn_chat_attach);
        layoutTypingIndicator = findViewById(R.id.layout_typing_indicator);
        tvTypingStatus = findViewById(R.id.tv_typing_status);

        btnChatInfo = findViewById(R.id.btn_chat_info);
        layoutReplyPreviewInput = findViewById(R.id.layout_reply_preview_input);
        tvReplyInputSender = findViewById(R.id.tv_reply_input_sender);
        tvReplyInputText = findViewById(R.id.tv_reply_input_text);
        btnCloseReplyInput = findViewById(R.id.btn_close_reply_input);

        if (btnCloseReplyInput != null) {
            btnCloseReplyInput.setOnClickListener(v -> cancelReplyMode());
        }

        // Populate header details
        tvName.setText(friendName);
        
        if (isGroup) {
            tvRole.setText(friendRole);
            tvRole.setTextColor(android.graphics.Color.parseColor("#E2E8F0"));
            if (tvChatBadge != null) {
                tvChatBadge.setText("Group");
                tvChatBadge.setBackgroundTintList(android.content.res.ColorStateList.valueOf(android.graphics.Color.parseColor("#3B82F6")));
                tvChatBadge.setTextColor(android.graphics.Color.WHITE);
            }
            if (btnChatInfo != null) {
                btnChatInfo.setVisibility(View.VISIBLE);
                btnChatInfo.setOnClickListener(v -> showGroupInfoDialog());
            }
        } else {
            String statusText;
            if (isOnline) {
                statusText = friendRole + " • Online";
                tvRole.setTextColor(android.graphics.Color.parseColor("#86EFAC")); // Soft green
            } else {
                statusText = friendRole + " • Last seen " + (lastSeen != null ? lastSeen : "recently");
                tvRole.setTextColor(android.graphics.Color.parseColor("#E2E8F0")); // Slate grey
            }
            tvRole.setText(statusText);
        }

        if (friendImageRes != 0) {
            ivProfile.setImageResource(friendImageRes);
        }
        ivProfile.setOnClickListener(v -> {
            if (friendImageRes != 0) {
                showFullScreenImage(friendImageRes);
            } else {
                showFullScreenImage(R.drawable.ic_person);
            }
        });

        btnBack.setOnClickListener(v -> finish());

        // Setup Chat messages from Persistent Singleton
        messageList = ChatManager.getInstance().getHistory(friendName);
        markPrecedingMessagesAsRead();

        adapter = new ChatMessageAdapter(messageList);
        rvMessages.setLayoutManager(new LinearLayoutManager(this));
        rvMessages.setAdapter(adapter);
        rvMessages.scrollToPosition(messageList.size() - 1);

        // Setup Swipe-to-Reply gesture on RecyclerView
        ItemTouchHelper.SimpleCallback swipeToReplyCallback = new ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.RIGHT) {
            @Override
            public boolean onMove(@NonNull RecyclerView recyclerView, @NonNull RecyclerView.ViewHolder viewHolder, @NonNull RecyclerView.ViewHolder target) {
                return false;
            }

            @Override
            public void onSwiped(@NonNull RecyclerView.ViewHolder viewHolder, int direction) {
                int position = viewHolder.getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && position < messageList.size()) {
                    ChatMessage message = messageList.get(position);
                    activeQuotedMessage = message;
                    if (layoutReplyPreviewInput != null) {
                        layoutReplyPreviewInput.setVisibility(View.VISIBLE);
                        tvReplyInputSender.setText("Replying to " + (message.isUser() ? "You" : 
                                (message.getSenderName() != null ? message.getSenderName() : friendName)));
                        tvReplyInputText.setText(message.getText() != null ? message.getText() : "[Attachment]");
                    }
                    adapter.notifyItemChanged(position);
                }
            }

            @Override
            public void onChildDraw(@NonNull Canvas c, @NonNull RecyclerView recyclerView,
                                    @NonNull RecyclerView.ViewHolder viewHolder, float dX, float dY,
                                    int actionState, boolean isCurrentlyActive) {
                if (actionState == ItemTouchHelper.ACTION_STATE_SWIPE && dX > 0) {
                    View itemView = viewHolder.itemView;
                    float limit = 150f;
                    float translationX = dX;
                    if (dX > limit) {
                        translationX = limit + (dX - limit) * 0.2f;
                    }
                    super.onChildDraw(c, recyclerView, viewHolder, translationX, dY, actionState, isCurrentlyActive);

                    Drawable icon = ContextCompat.getDrawable(ChatActivity.this, R.drawable.ic_chat);
                    if (icon != null) {
                        icon.setTint(android.graphics.Color.parseColor("#3B82F6"));
                        int itemHeight = itemView.getBottom() - itemView.getTop();
                        int iconHeight = icon.getIntrinsicHeight();
                        int iconWidth = icon.getIntrinsicWidth();

                        int top = itemView.getTop() + (itemHeight - iconHeight) / 2;
                        int left = itemView.getLeft() + 40;
                        int right = left + iconWidth;
                        int bottom = top + iconHeight;

                        if (translationX > 20) {
                            float scale = Math.min(1.0f, translationX / limit);
                            int centerX = (left + right) / 2;
                            int centerY = (top + bottom) / 2;

                            int w = (int) (iconWidth * scale);
                            int h = (int) (iconHeight * scale);

                            icon.setBounds(centerX - w/2, centerY - h/2, centerX + w/2, centerY + h/2);
                            icon.draw(c);
                        }
                    }
                } else {
                    super.onChildDraw(c, recyclerView, viewHolder, dX, dY, actionState, isCurrentlyActive);
                }
            }
        };
        new ItemTouchHelper(swipeToReplyCallback).attachToRecyclerView(rvMessages);

        // Auto-scroll RecyclerView when keyboard opens
        rvMessages.addOnLayoutChangeListener((v, left, top, right, bottom, oldLeft, oldTop, oldRight, oldBottom) -> {
            if (bottom < oldBottom) {
                if (messageList != null && messageList.size() > 0) {
                    rvMessages.postDelayed(() -> rvMessages.scrollToPosition(messageList.size() - 1), 50);
                }
            }
        });

        // Bind UI Views for Voice Recording
        btnRecordVoice = findViewById(R.id.btn_record_voice);
        layoutRecordingPanel = findViewById(R.id.layout_recording_panel);
        layoutTextInput = findViewById(R.id.layout_text_input);
        tvRecordingTimer = findViewById(R.id.tv_recording_timer);
        btnSendAudio = findViewById(R.id.btn_send_audio);
        btnCancelRecording = findViewById(R.id.btn_cancel_recording);
        viewRecordingDot = findViewById(R.id.view_recording_dot);

        // Initialize Send button as disabled and semi-transparent
        btnSend.setEnabled(false);
        btnSend.setAlpha(0.5f);

        // TextWatcher to toggle Send button enable/disable state
        etInput.addTextChangedListener(new android.text.TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (s.toString().trim().isEmpty()) {
                    btnSend.setEnabled(false);
                    btnSend.setAlpha(0.5f);
                } else {
                    btnSend.setEnabled(true);
                    btnSend.setAlpha(1.0f);
                }
            }

            @Override
            public void afterTextChanged(android.text.Editable s) {}
        });

        if (btnRecordVoice != null) {
            btnRecordVoice.setOnClickListener(v -> {
                if (ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO)
                        == PackageManager.PERMISSION_GRANTED) {
                    startVoiceRecording();
                } else {
                    ActivityCompat.requestPermissions(
                            this,
                            new String[]{Manifest.permission.RECORD_AUDIO},
                            PERMISSION_REQUEST_RECORD_AUDIO
                    );
                }
            });
        }
        if (btnCancelRecording != null) {
            btnCancelRecording.setOnClickListener(v -> stopVoiceRecording(true));
        }
        if (btnSendAudio != null) {
            btnSendAudio.setOnClickListener(v -> stopVoiceRecording(false));
        }

        // Send Button click action
        btnSend.setOnClickListener(v -> {
            String text = etInput.getText().toString().trim();
            if (!text.isEmpty()) {
                sendMessage(text);
            }
        });

        // Attach Button click action
        if (btnAttach != null) {
            btnAttach.setOnClickListener(v -> showAttachmentDialog());
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        isVisible = true;
    }

    @Override
    protected void onPause() {
        super.onPause();
        isVisible = false;
        if (isRecording) {
            stopVoiceRecording(true);
        }
        ChatMessageAdapter.cleanup();
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);

        isGroup = intent.getBooleanExtra("is_group", false);
        friendName = intent.getStringExtra("friend_name");
        friendRole = intent.getStringExtra("friend_role");
        friendImageRes = intent.getIntExtra("friend_image", R.drawable.ic_person);
        boolean isOnline = intent.getBooleanExtra("friend_online", true);
        String lastSeen = intent.getStringExtra("friend_last_seen");

        if (friendName == null) friendName = isGroup ? "Production Group" : "Creative Partner";
        if (friendRole == null) friendRole = isGroup ? "StarFrame Project Team" : "Co-Creator";

        TextView tvName = findViewById(R.id.tv_chat_name);
        TextView tvRole = findViewById(R.id.tv_chat_role);
        ShapeableImageView ivProfile = findViewById(R.id.iv_chat_profile);
        TextView tvChatBadge = findViewById(R.id.tv_chat_badge);

        tvName.setText(friendName);
        
        if (isGroup) {
            tvRole.setText(friendRole);
            tvRole.setTextColor(android.graphics.Color.parseColor("#E2E8F0"));
            if (tvChatBadge != null) {
                tvChatBadge.setText("Group");
                tvChatBadge.setBackgroundTintList(android.content.res.ColorStateList.valueOf(android.graphics.Color.parseColor("#3B82F6")));
                tvChatBadge.setTextColor(android.graphics.Color.WHITE);
            }
        } else {
            String statusText;
            if (isOnline) {
                statusText = friendRole + " • Online";
                tvRole.setTextColor(android.graphics.Color.parseColor("#86EFAC"));
            } else {
                statusText = friendRole + " • Last seen " + (lastSeen != null ? lastSeen : "recently");
                tvRole.setTextColor(android.graphics.Color.parseColor("#E2E8F0"));
            }
            tvRole.setText(statusText);
        }

        if (friendImageRes != 0) {
            ivProfile.setImageResource(friendImageRes);
        }
        ivProfile.setOnClickListener(v -> {
            if (friendImageRes != 0) {
                showFullScreenImage(friendImageRes);
            } else {
                showFullScreenImage(R.drawable.ic_person);
            }
        });

        // Rebind list
        messageList = ChatManager.getInstance().getHistory(friendName);
        markPrecedingMessagesAsRead();
        adapter = new ChatMessageAdapter(messageList);
        rvMessages.setAdapter(adapter);
        rvMessages.scrollToPosition(messageList.size() - 1);
    }

    private void sendMessage(String text) {
        ChatMessage userMsg = new ChatMessage(text, true);
        sendMessage(userMsg);
    }

    private void sendMessage(ChatMessage msg) {
        if (isGroup) {
            msg.setSenderName("You");
        }
        
        if (activeQuotedMessage != null) {
            msg.setQuotedMessageText(activeQuotedMessage.getText());
            msg.setQuotedMessageSender(activeQuotedMessage.isUser() ? "You" : 
                    (activeQuotedMessage.getSenderName() != null ? activeQuotedMessage.getSenderName() : friendName));
            cancelReplyMode();
        }
        
        ChatManager.getInstance().addMessage(friendName, msg);
        adapter.notifyItemInserted(messageList.size() - 1);
        rvMessages.scrollToPosition(messageList.size() - 1);
        etInput.setText("");

        // Show typing indicator in the chat
        showTypingIndicator();

        // Simulate reply after 1.5 seconds
        new Handler().postDelayed(() -> {
            hideTypingIndicator();
            
            // Mark all preceding user messages as read when reply is received
            boolean changed = false;
            for (ChatMessage m : messageList) {
                if (m.isUser() && !m.isRead()) {
                    m.setRead(true);
                    changed = true;
                }
            }
            if (changed && isVisible) {
                adapter.notifyDataSetChanged();
            }

            ChatMessage replyMsg;
            if (isGroup) {
                replyMsg = generateGroupReply();
            } else {
                replyMsg = new ChatMessage(generateSimulatedReply(), false);
            }
            
            ChatManager.getInstance().addMessage(friendName, replyMsg);

            if (isVisible) {
                adapter.notifyItemInserted(messageList.size() - 1);
                rvMessages.scrollToPosition(messageList.size() - 1);
            } else {
                showNotification(isGroup ? replyMsg.getSenderName() : friendName, 
                        replyMsg.getType() == ChatMessage.TYPE_TEXT ? replyMsg.getText() : "Sent an attachment");
            }
        }, 1500);
    }

    private void showTypingIndicator() {
        if (layoutTypingIndicator != null) {
            layoutTypingIndicator.setVisibility(View.VISIBLE);
            if (isGroup) {
                String[] members = {"vijay", "krishna", "dhanush", "madesh"};
                String randomMember = members[new Random().nextInt(members.length)];
                tvTypingStatus.setText(randomMember + " is typing...");
            } else {
                tvTypingStatus.setText(friendName + " is typing...");
            }
        }
    }

    private void hideTypingIndicator() {
        if (layoutTypingIndicator != null) {
            layoutTypingIndicator.setVisibility(View.GONE);
        }
    }

    private ChatMessage generateGroupReply() {
        String[] members = {"vijay", "krishna", "dhanush", "madesh"};
        String replier = members[new Random().nextInt(members.length)];
        String replyText = "";
        
        if ("vijay".equals(replier)) {
            String[] replies = {
                "Good shot list progression. Let's make sure the tracking speed matches the dialogue flow.",
                "Let's lock the over-the-shoulder positions on the Staging Board before rehearsal.",
                "I like the standoff preset dhanush shared. Let's check it on the StarFrame canvas."
            };
            replyText = replies[new Random().nextInt(replies.length)];
        } else if ("krishna".equals(replier)) {
            String[] replies = {
                "I prefer having the table barrier in the interrogation scene. It gives us great physical boundaries to play with.",
                "This camera setup gives me enough space to move naturally. Let's keep it.",
                "Can we do a close-up for the final dialogue cut? The tension will translate much better."
            };
            replyText = replies[new Random().nextInt(replies.length)];
        } else if ("dhanush".equals(replier)) {
            String[] replies = {
                "I'll align Camera B to capture the profile silhouette of Actor A. It will look very dramatic.",
                "Let's keep the active camera on the left of the axis of action to maintain the 180 degree line.",
                "I think the OTS layout works perfectly for this framing. Let me know if you want to test it."
            };
            replyText = replies[new Random().nextInt(replies.length)];
        } else {
            String[] replies = {
                "Standoff coverage is excellent. We should make sure the background elements are out of focus.",
                "Remember, visual subtext is key. The table distance between actors tells the story.",
                "Let's review the blocking path simulation. It looks clean and well-timed."
            };
            replyText = replies[new Random().nextInt(replies.length)];
        }
        
        return new ChatMessage(replyText, false, replier);
    }

    private void showAttachmentDialog() {
        String[] options = {
            "Camera (Take Photo)",
            "Gallery (Select Photo/Video)"
        };
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Share Attachment");
        builder.setItems(options, (dialog, which) -> {
            if (which == 0) {
                if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                        == PackageManager.PERMISSION_GRANTED) {
                    openCameraCapture();
                } else {
                    ActivityCompat.requestPermissions(
                            this,
                            new String[]{Manifest.permission.CAMERA},
                            PERMISSION_REQUEST_CAMERA
                    );
                }
            } else if (which == 1) {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    boolean hasImages = ContextCompat.checkSelfPermission(this, Manifest.permission.READ_MEDIA_IMAGES) == PackageManager.PERMISSION_GRANTED;
                    boolean hasVideos = ContextCompat.checkSelfPermission(this, Manifest.permission.READ_MEDIA_VIDEO) == PackageManager.PERMISSION_GRANTED;
                    if (hasImages && hasVideos) {
                        openGalleryPicker();
                    } else {
                        ActivityCompat.requestPermissions(
                                this,
                                new String[]{Manifest.permission.READ_MEDIA_IMAGES, Manifest.permission.READ_MEDIA_VIDEO},
                                PERMISSION_REQUEST_GALLERY
                        );
                    }
                } else {
                    if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE)
                            == PackageManager.PERMISSION_GRANTED) {
                        openGalleryPicker();
                    } else {
                        ActivityCompat.requestPermissions(
                                this,
                                new String[]{Manifest.permission.READ_EXTERNAL_STORAGE},
                                PERMISSION_REQUEST_GALLERY
                        );
                    }
                }
            }
        });
        builder.show();
    }

    private void openCameraCapture() {
        Intent intent = new Intent(android.provider.MediaStore.ACTION_IMAGE_CAPTURE);
        try {
            startActivityForResult(intent, 3002);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void openFilePicker() {
        Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
        intent.setType("*/*");
        try {
            startActivityForResult(Intent.createChooser(intent, "Select File to Share"), 3003);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showPresetSelectorDialog() {
        String[] presets = {"Over-the-Shoulder Dialog", "Dramatic Standoff Wide", "Interrogation Setup"};
        String[] keys = {"ots", "standoff", "interrogation"};
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Select Staging Preset");
        builder.setItems(presets, (dialog, which) -> {
            ChatMessage msg = new ChatMessage(keys[which], presets[which], true);
            sendMessage(msg);
        });
        builder.show();
    }

    private void showImageSelectorDialog() {
        String[] images = {"Storyboard Scene A", "Production Sketch B", "Lighting Grid Plan"};
        int[] drawables = {R.drawable.cinema_banner_1, R.drawable.cinema_banner_3, R.drawable.learning};
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Select Production Asset");
        builder.setItems(images, (dialog, which) -> {
            String uriStr = "android.resource://" + getPackageName() + "/" + drawables[which];
            ChatMessage msg = new ChatMessage(uriStr, true, ChatMessage.TYPE_IMAGE);
            sendMessage(msg);
        });
        builder.show();
    }

    private void openGalleryPicker() {
        Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
        intent.setType("*/*");
        String[] mimeTypes = {"image/*", "video/*"};
        intent.putExtra(Intent.EXTRA_MIME_TYPES, mimeTypes);
        try {
            startActivityForResult(Intent.createChooser(intent, "Select Image or Video"), 3001);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showStickersSelectorDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View view = getLayoutInflater().inflate(R.layout.dialog_stickers, null);
        builder.setView(view);
        AlertDialog dialog = builder.create();

        view.findViewById(R.id.btn_sticker_clapperboard).setOnClickListener(v -> {
            sendSticker(R.drawable.ic_clapperboard_pro);
            dialog.dismiss();
        });
        view.findViewById(R.id.btn_sticker_cinematography).setOnClickListener(v -> {
            sendSticker(R.drawable.ic_cinematography_pro);
            dialog.dismiss();
        });
        view.findViewById(R.id.btn_sticker_script).setOnClickListener(v -> {
            sendSticker(R.drawable.ic_script_pro);
            dialog.dismiss();
        });
        view.findViewById(R.id.btn_sticker_editing).setOnClickListener(v -> {
            sendSticker(R.drawable.ic_editing_pro);
            dialog.dismiss();
        });

        dialog.show();
    }

    private void sendSticker(int stickerResId) {
        ChatMessage msg = new ChatMessage(stickerResId, true);
        sendMessage(msg);
    }

    private void startVoiceRecording() {
        // Hide soft keyboard
        android.view.inputmethod.InputMethodManager imm = (android.view.inputmethod.InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
        if (imm != null && etInput != null) {
            imm.hideSoftInputFromWindow(etInput.getWindowToken(), 0);
        }

        if (layoutTextInput != null) {
            layoutTextInput.setVisibility(View.GONE);
        }
        if (layoutRecordingPanel != null) {
            layoutRecordingPanel.setVisibility(View.VISIBLE);
        }
        isRecording = true;
        recordingSeconds = 0;
        if (tvRecordingTimer != null) {
            tvRecordingTimer.setText("Recording 0:00");
        }

        // Setup MediaRecorder
        try {
            java.io.File cacheDir = getCacheDir();
            java.io.File audioFile = java.io.File.createTempFile("voice_note_", ".mp4", cacheDir);
            audioFilePath = audioFile.getAbsolutePath();

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                mediaRecorder = new android.media.MediaRecorder(this);
            } else {
                mediaRecorder = new android.media.MediaRecorder();
            }
            mediaRecorder.setAudioSource(android.media.MediaRecorder.AudioSource.MIC);
            mediaRecorder.setOutputFormat(android.media.MediaRecorder.OutputFormat.MPEG_4);
            mediaRecorder.setAudioEncoder(android.media.MediaRecorder.AudioEncoder.AAC);
            mediaRecorder.setOutputFile(audioFilePath);
            mediaRecorder.prepare();
            mediaRecorder.start();
        } catch (Exception e) {
            e.printStackTrace();
            android.widget.Toast.makeText(this, "Failed to start recording: " + e.getMessage(), android.widget.Toast.LENGTH_SHORT).show();
            stopVoiceRecording(true);
            return;
        }

        recordingHandler = new Handler(android.os.Looper.getMainLooper());
        recordingRunnable = new Runnable() {
            @Override
            public void run() {
                if (isRecording) {
                    recordingSeconds++;
                    int mins = recordingSeconds / 60;
                    int secs = recordingSeconds % 60;
                    if (tvRecordingTimer != null) {
                        tvRecordingTimer.setText(String.format("Recording %d:%02d", mins, secs));
                    }
                    if (viewRecordingDot != null) {
                        viewRecordingDot.setVisibility(
                                viewRecordingDot.getVisibility() == View.VISIBLE ? View.INVISIBLE : View.VISIBLE
                        );
                    }
                    recordingHandler.postDelayed(this, 1000);
                }
            }
        };
        recordingHandler.postDelayed(recordingRunnable, 1000);
    }

    private void stopVoiceRecording(boolean cancel) {
        isRecording = false;
        if (recordingHandler != null && recordingRunnable != null) {
            recordingHandler.removeCallbacks(recordingRunnable);
        }

        if (mediaRecorder != null) {
            try {
                mediaRecorder.stop();
                mediaRecorder.release();
            } catch (Exception e) {
                e.printStackTrace();
            }
            mediaRecorder = null;
        }

        if (layoutRecordingPanel != null) {
            layoutRecordingPanel.setVisibility(View.GONE);
        }
        if (layoutTextInput != null) {
            layoutTextInput.setVisibility(View.VISIBLE);
        }
        if (viewRecordingDot != null) {
            viewRecordingDot.setVisibility(View.VISIBLE);
        }

        if (!cancel && audioFilePath != null) {
            int finalDuration = recordingSeconds > 0 ? recordingSeconds : 1;
            ChatMessage audioMsg = new ChatMessage(audioFilePath, finalDuration, true);
            sendMessage(audioMsg);
        } else {
            if (audioFilePath != null) {
                try {
                    new java.io.File(audioFilePath).delete();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        audioFilePath = null;
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK) {
            if (requestCode == 3001 && data != null) { // Gallery Pick
                Uri selectedMediaUri = data.getData();
                if (selectedMediaUri != null) {
                    String mimeType = getContentResolver().getType(selectedMediaUri);
                    boolean isVideo = mimeType != null && mimeType.startsWith("video");
                    
                    int msgType = isVideo ? ChatMessage.TYPE_VIDEO : ChatMessage.TYPE_IMAGE;
                    ChatMessage msg = new ChatMessage(selectedMediaUri.toString(), true, msgType);
                    sendMessage(msg);
                }
            } else if (requestCode == 3002) { // Camera Capture
                Uri imageUri = null;
                if (data != null && data.getExtras() != null) {
                    android.graphics.Bitmap bitmap = (android.graphics.Bitmap) data.getExtras().get("data");
                    if (bitmap != null) {
                        try {
                            java.io.File cacheDir = getCacheDir();
                            java.io.File tempFile = java.io.File.createTempFile("camera_capture_", ".jpg", cacheDir);
                            java.io.FileOutputStream out = new java.io.FileOutputStream(tempFile);
                            bitmap.compress(android.graphics.Bitmap.CompressFormat.JPEG, 100, out);
                            out.flush();
                            out.close();
                            imageUri = Uri.fromFile(tempFile);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
                
                String uriString;
                if (imageUri != null) {
                    uriString = imageUri.toString();
                } else {
                    uriString = "android.resource://" + getPackageName() + "/" + R.drawable.cinema_banner_1;
                }
                
                ChatMessage msg = new ChatMessage(uriString, true, ChatMessage.TYPE_IMAGE);
                sendMessage(msg);
            } else if (requestCode == 3003 && data != null) { // File Pick
                Uri selectedFileUri = data.getData();
                if (selectedFileUri != null) {
                    String fileName = "Shared Document.pdf";
                    try {
                        android.database.Cursor cursor = getContentResolver().query(selectedFileUri, null, null, null, null);
                        if (cursor != null && cursor.moveToFirst()) {
                            int nameIndex = cursor.getColumnIndex(android.provider.OpenableColumns.DISPLAY_NAME);
                            if (nameIndex != -1) {
                                fileName = cursor.getString(nameIndex);
                            }
                            cursor.close();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    ChatMessage msg = new ChatMessage("📄 Shared File: " + fileName, true);
                    sendMessage(msg);
                }
            }
        }
    }

    private void markPrecedingMessagesAsRead() {
        if (messageList != null && !messageList.isEmpty()) {
            boolean hasFriendMessage = false;
            for (ChatMessage msg : messageList) {
                if (!msg.isUser()) {
                    hasFriendMessage = true;
                    break;
                }
            }
            if (hasFriendMessage) {
                for (ChatMessage msg : messageList) {
                    if (msg.isUser()) {
                        msg.setRead(true);
                    }
                }
            }
        }
    }

    private void showNotification(String senderName, String messageText) {
        Intent intent = new Intent(this, ChatActivity.class);
        intent.putExtra("friend_name", friendName);
        intent.putExtra("friend_role", friendRole);
        intent.putExtra("friend_image", friendImageRes);
        intent.putExtra("friend_online", getIntent().getBooleanExtra("friend_online", true));
        intent.putExtra("friend_last_seen", getIntent().getStringExtra("friend_last_seen"));
        intent.putExtra("is_group", isGroup);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);

        PendingIntent pendingIntent = PendingIntent.getActivity(
                this,
                0,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_chat)
                .setContentTitle(senderName)
                .setContentText(messageText)
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setContentIntent(pendingIntent)
                .setAutoCancel(true);

        NotificationManagerCompat notificationManager = NotificationManagerCompat.from(this);
        try {
            if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU ||
                ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED) {
                notificationManager.notify(NOTIFICATION_ID, builder.build());
            }
        } catch (SecurityException e) {
            e.printStackTrace();
        }
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID,
                    "Direct Messages",
                    NotificationManager.IMPORTANCE_HIGH
            );
            channel.setDescription("Notifications for StarFrame chat messages");
            NotificationManager manager = getSystemService(NotificationManager.class);
            if (manager != null) {
                manager.createNotificationChannel(channel);
            }
        }
    }

    private void checkNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(
                        this,
                        new String[]{Manifest.permission.POST_NOTIFICATIONS},
                        PERMISSION_REQUEST_CODE
                );
            }
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == PERMISSION_REQUEST_CAMERA) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                openCameraCapture();
            } else {
                android.widget.Toast.makeText(this, "Camera permission is required to capture photo", android.widget.Toast.LENGTH_SHORT).show();
            }
        } else if (requestCode == PERMISSION_REQUEST_GALLERY) {
            boolean allGranted = true;
            for (int res : grantResults) {
                if (res != PackageManager.PERMISSION_GRANTED) {
                    allGranted = false;
                    break;
                }
            }
            if (allGranted) {
                openGalleryPicker();
            } else {
                android.widget.Toast.makeText(this, "Storage permission is required to select photos and videos", android.widget.Toast.LENGTH_SHORT).show();
            }
        } else if (requestCode == PERMISSION_REQUEST_RECORD_AUDIO) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                startVoiceRecording();
            } else {
                android.widget.Toast.makeText(this, "Microphone permission is required to record voice notes", android.widget.Toast.LENGTH_SHORT).show();
            }
        }
    }

    private String generateSimulatedReply() {
        String[] generalReplies = {
            "That sounds like a solid plan. Let's lock the shot list first.",
            "Make sure to test that angle on the Staging Board! Keep an eye on the 180° line.",
            "Should we do a close-up or a medium shot for this sequence? Pacing-wise, close-ups build great tension.",
            "I'll review the script changes today. Let's get together tomorrow on the shoot location.",
            "Awesome! Let's connect soon and finalize the blocking paths.",
            "Remember to coordinate the lighting cues with the actor blocking paths, it makes a huge difference in post."
        };

        if (friendRole.toLowerCase().contains("director")) {
            String[] directorReplies = {
                "As a director, I feel this block is crucial. Let's make sure the actor sightlines are directly connecting.",
                "Let's check the blocking on the StarFrame grid. We need to establish dominance in this scene.",
                "Excellent choice. We will start shooting this dialog cut using over-the-shoulder presets."
            };
            return directorReplies[new Random().nextInt(directorReplies.length)];
        } else if (friendRole.toLowerCase().contains("dop") || friendRole.toLowerCase().contains("cinematographer")) {
            String[] dopReplies = {
                "I'm thinking we use a 50mm lens for this master framing. Let's keep the camera placement active.",
                "The lighting on that table barrier is going to look beautiful. Let's compose a silhouette shot.",
                "Let's move Camera B closer to the actors for a dynamic low-angle wide shot."
            };
            return dopReplies[new Random().nextInt(dopReplies.length)];
        }

        return generalReplies[new Random().nextInt(generalReplies.length)];
    }

    public void showReactionsAndReplySheet(ChatMessage message, int position) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View view = getLayoutInflater().inflate(R.layout.dialog_reactions, null);
        builder.setView(view);
        AlertDialog dialog = builder.create();

        // 1. Bind emoji clicks
        view.findViewById(R.id.emoji_like).setOnClickListener(v -> {
            message.setReactionEmoji("👍");
            adapter.notifyItemChanged(position);
            dialog.dismiss();
        });
        view.findViewById(R.id.emoji_love).setOnClickListener(v -> {
            message.setReactionEmoji("❤️");
            adapter.notifyItemChanged(position);
            dialog.dismiss();
        });
        view.findViewById(R.id.emoji_clapper).setOnClickListener(v -> {
            message.setReactionEmoji("🎬");
            adapter.notifyItemChanged(position);
            dialog.dismiss();
        });
        view.findViewById(R.id.emoji_camera).setOnClickListener(v -> {
            message.setReactionEmoji("📷");
            adapter.notifyItemChanged(position);
            dialog.dismiss();
        });
        view.findViewById(R.id.emoji_fire).setOnClickListener(v -> {
            message.setReactionEmoji("🔥");
            adapter.notifyItemChanged(position);
            dialog.dismiss();
        });
        view.findViewById(R.id.emoji_clear).setOnClickListener(v -> {
            message.setReactionEmoji(null);
            adapter.notifyItemChanged(position);
            dialog.dismiss();
        });

        // 2. Bind actions clicks
        view.findViewById(R.id.btn_action_reply).setOnClickListener(v -> {
            activeQuotedMessage = message;
            if (layoutReplyPreviewInput != null) {
                layoutReplyPreviewInput.setVisibility(View.VISIBLE);
                tvReplyInputSender.setText("Replying to " + (message.isUser() ? "You" : 
                        (message.getSenderName() != null ? message.getSenderName() : friendName)));
                tvReplyInputText.setText(message.getText() != null ? message.getText() : "[Attachment]");
            }
            dialog.dismiss();
        });

        view.findViewById(R.id.btn_action_forward).setOnClickListener(v -> {
            dialog.dismiss();
            forwardMessage(message);
        });

        View btnShare = view.findViewById(R.id.btn_action_share);
        View separatorShare = view.findViewById(R.id.separator_share);
        if (message.getType() == ChatMessage.TYPE_IMAGE || message.getType() == ChatMessage.TYPE_VIDEO) {
            if (btnShare != null) {
                btnShare.setVisibility(View.VISIBLE);
                btnShare.setOnClickListener(v -> {
                    dialog.dismiss();
                    shareMessageExternally(message);
                });
            }
            if (separatorShare != null) {
                separatorShare.setVisibility(View.VISIBLE);
            }
        } else {
            if (btnShare != null) {
                btnShare.setVisibility(View.GONE);
            }
            if (separatorShare != null) {
                separatorShare.setVisibility(View.GONE);
            }
        }

        dialog.show();
    }

    private void cancelReplyMode() {
        activeQuotedMessage = null;
        if (layoutReplyPreviewInput != null) {
            layoutReplyPreviewInput.setVisibility(View.GONE);
        }
    }

    public void showFullScreenImage(int imageResId) {
        android.app.Dialog fullDialog = new android.app.Dialog(this, android.R.style.Theme_Black_NoTitleBar_Fullscreen);
        fullDialog.setContentView(R.layout.dialog_full_image);
        ImageView ivFull = fullDialog.findViewById(R.id.full_view_image);
        ImageView btnClose = fullDialog.findViewById(R.id.btn_close_dialog);

        if (imageResId != 0) {
            ivFull.setImageResource(imageResId);
        } else {
            ivFull.setImageResource(R.drawable.ic_person);
        }

        btnClose.setOnClickListener(v -> fullDialog.dismiss());
        fullDialog.show();
    }

    public void showFullScreenImage(String imageUri) {
        android.app.Dialog fullDialog = new android.app.Dialog(this, android.R.style.Theme_Black_NoTitleBar_Fullscreen);
        fullDialog.setContentView(R.layout.dialog_full_image);
        ImageView ivFull = fullDialog.findViewById(R.id.full_view_image);
        ImageView btnClose = fullDialog.findViewById(R.id.btn_close_dialog);

        if (imageUri != null) {
            try {
                ivFull.setImageURI(Uri.parse(imageUri));
            } catch (Exception e) {
                if (imageUri.startsWith("android.resource://")) {
                    ivFull.setImageURI(Uri.parse(imageUri));
                } else {
                    ivFull.setImageResource(R.drawable.cinema_banner_1);
                }
            }
        } else {
            ivFull.setImageResource(R.drawable.cinema_banner_1);
        }

        btnClose.setOnClickListener(v -> fullDialog.dismiss());
        fullDialog.show();
    }

    public void showFullScreenVideo(String videoUri) {
        android.app.Dialog fullDialog = new android.app.Dialog(this, android.R.style.Theme_Black_NoTitleBar_Fullscreen);
        fullDialog.setContentView(R.layout.dialog_full_video);
        android.widget.VideoView videoView = fullDialog.findViewById(R.id.full_view_video);
        ImageView btnClose = fullDialog.findViewById(R.id.btn_close_dialog);

        if (videoUri != null) {
            try {
                videoView.setVideoURI(Uri.parse(videoUri));
                
                // Add media controller for play, pause, seek
                android.widget.MediaController mediaController = new android.widget.MediaController(this);
                mediaController.setAnchorView(videoView);
                videoView.setMediaController(mediaController);
                
                // Start playing automatically
                videoView.setOnPreparedListener(mp -> {
                    mp.setLooping(false);
                    videoView.start();
                });
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        btnClose.setOnClickListener(v -> {
            try {
                if (videoView.isPlaying()) {
                    videoView.stopPlayback();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            fullDialog.dismiss();
        });
        
        fullDialog.setOnDismissListener(dialog -> {
            try {
                if (videoView.isPlaying()) {
                    videoView.stopPlayback();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        fullDialog.show();
    }

    private void showGroupInfoDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View view = getLayoutInflater().inflate(R.layout.dialog_group_info, null);
        builder.setView(view);
        AlertDialog dialog = builder.create();
        dialog.show();
    }

    private static class ForwardTarget {
        String name;
        String role;
        int avatarResId;
        boolean isGroup;

        ForwardTarget(String name, String role, int avatarResId, boolean isGroup) {
            this.name = name;
            this.role = role;
            this.avatarResId = avatarResId;
            this.isGroup = isGroup;
        }
    }

    private List<Friend> getMutualFriends() {
        List<Friend> list = new ArrayList<>();
        list.add(new Friend("vijay", "0987654321", "Director", R.drawable.professional, true));
        list.add(new Friend("krishna", "0987654322", "Actor", R.drawable.img_cast, true));
        list.add(new Friend("dhanush", "0987654323", "DOP (Cinematographer)", R.drawable.img_dop, true));
        list.add(new Friend("madesh", "0987654324", "Director", R.drawable.curator, true));
        list.add(new Friend("cheziyan", "0987654325", "Junior Editor", R.drawable.curator, true));
        return list;
    }

    private void forwardMessage(ChatMessage message) {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this);
        View sheetView = getLayoutInflater().inflate(R.layout.dialog_forward_message, null);
        bottomSheetDialog.setContentView(sheetView);

        RecyclerView rvForwardTargets = sheetView.findViewById(R.id.rvForwardTargets);
        rvForwardTargets.setLayoutManager(new LinearLayoutManager(this));

        List<ForwardTarget> targets = new ArrayList<>();
        // Add mutual followers (in-app friends)
        for (Friend f : getMutualFriends()) {
            targets.add(new ForwardTarget(f.getName(), f.getRole(), f.getImageResId(), false));
        }
        // Add active groups
        for (Group g : GroupManager.getInstance().getGroups()) {
            targets.add(new ForwardTarget(g.getGroupName(), "Group Chat (" + g.getMembers().size() + " crew)", R.drawable.starframe_logo, true));
        }

        ForwardTargetsAdapter forwardAdapter = new ForwardTargetsAdapter(targets, message, bottomSheetDialog);
        rvForwardTargets.setAdapter(forwardAdapter);

        bottomSheetDialog.show();
    }

    private class ForwardTargetsAdapter extends RecyclerView.Adapter<ForwardTargetsAdapter.ViewHolder> {
        private final List<ForwardTarget> targetsList;
        private final ChatMessage messageToForward;
        private final BottomSheetDialog bottomSheetDialog;

        ForwardTargetsAdapter(List<ForwardTarget> targetsList, ChatMessage messageToForward, BottomSheetDialog bottomSheetDialog) {
            this.targetsList = targetsList;
            this.messageToForward = messageToForward;
            this.bottomSheetDialog = bottomSheetDialog;
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(ChatActivity.this).inflate(R.layout.item_friend, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            ForwardTarget target = targetsList.get(position);
            holder.tvName.setText(target.name);
            holder.tvRole.setText(target.role);
            
            if (target.avatarResId != 0) {
                holder.ivProfile.setImageResource(target.avatarResId);
            }

            // Style role badge
            String roleLower = target.role.toLowerCase();
            int bgColor, textColor;
            if (target.isGroup) {
                bgColor = Color.parseColor("#FEF3C7"); // Light Amber
                textColor = Color.parseColor("#D97706"); // Gold
            } else if (roleLower.contains("director")) {
                bgColor = Color.parseColor("#EFF6FF"); // Light Blue
                textColor = Color.parseColor("#1D4ED8"); // Blue
            } else if (roleLower.contains("cinematographer") || roleLower.contains("dop")) {
                bgColor = Color.parseColor("#FAF5FF"); // Light Purple
                textColor = Color.parseColor("#7E22CE"); // Purple
            } else if (roleLower.contains("actor")) {
                bgColor = Color.parseColor("#FFF7ED"); // Light Orange
                textColor = Color.parseColor("#C2410C"); // Orange
            } else if (roleLower.contains("screenwriter") || roleLower.contains("writer")) {
                bgColor = Color.parseColor("#ECFDF5"); // Light Emerald
                textColor = Color.parseColor("#047857"); // Emerald
            } else if (roleLower.contains("editor")) {
                bgColor = Color.parseColor("#FFF1F2"); // Light Rose
                textColor = Color.parseColor("#BE123C"); // Rose
            } else if (roleLower.contains("music")) {
                bgColor = Color.parseColor("#F0FDFA"); // Light Cyan
                textColor = Color.parseColor("#0F766E"); // Cyan
            } else {
                bgColor = Color.parseColor("#F1F5F9"); // Light Slate
                textColor = Color.parseColor("#475569"); // Slate
            }
            holder.tvRole.setBackgroundResource(R.drawable.bg_role_tag);
            holder.tvRole.setBackgroundTintList(ColorStateList.valueOf(bgColor));
            holder.tvRole.setTextColor(textColor);

            // Hide unneeded components in selection row
            holder.btnWhatsapp.setVisibility(View.GONE);
            holder.ivSelectionBadge.setVisibility(View.GONE);
            holder.viewOnlineIndicator.setVisibility(View.GONE);
            holder.tvStatus.setVisibility(View.GONE);

            holder.itemView.setOnClickListener(v -> {
                // Perform forwarding copy
                ChatMessage copy = new ChatMessage(messageToForward.getText(), true);
                copy.setType(messageToForward.getType());
                copy.setImageUri(messageToForward.getImageUri());
                copy.setBlockingPresetKey(messageToForward.getBlockingPresetKey());
                copy.setBlockingPresetTitle(messageToForward.getBlockingPresetTitle());
                copy.setDuration(messageToForward.getDuration());
                copy.setStickerResId(messageToForward.getStickerResId());
                copy.setQuotedMessageText(messageToForward.getQuotedMessageText());
                copy.setQuotedMessageSender(messageToForward.getQuotedMessageSender());
                copy.setReactionEmoji(messageToForward.getReactionEmoji());

                // Deliver message to selected target via ChatManager
                ChatManager.getInstance().addMessage(target.name, copy);
                android.widget.Toast.makeText(ChatActivity.this, "Message forwarded to " + target.name, android.widget.Toast.LENGTH_SHORT).show();

                // If forwarding to current open chat, notify and scroll
                if (target.name.equalsIgnoreCase(friendName)) {
                    adapter.notifyItemInserted(messageList.size() - 1);
                    rvMessages.scrollToPosition(messageList.size() - 1);
                }

                bottomSheetDialog.dismiss();
            });
        }

        @Override
        public int getItemCount() {
            return targetsList.size();
        }

        class ViewHolder extends RecyclerView.ViewHolder {
            View rootLayout;
            ShapeableImageView ivProfile;
            android.widget.ImageView ivSelectionBadge;
            android.view.View viewOnlineIndicator;
            TextView tvName, tvRole, tvStatus;
            ImageButton btnWhatsapp;

            ViewHolder(@NonNull View itemView) {
                super(itemView);
                rootLayout = itemView.findViewById(R.id.root_layout);
                ivProfile = itemView.findViewById(R.id.ivFriendProfile);
                ivSelectionBadge = itemView.findViewById(R.id.ivSelectionBadge);
                viewOnlineIndicator = itemView.findViewById(R.id.viewOnlineIndicator);
                tvName = itemView.findViewById(R.id.tvFriendName);
                tvRole = itemView.findViewById(R.id.tvFriendRole);
                tvStatus = itemView.findViewById(R.id.tvFriendStatus);
                btnWhatsapp = itemView.findViewById(R.id.btnWhatsappFriend);
            }
        }
    }

    private void shareMessageExternally(ChatMessage message) {
        Intent sendIntent = new Intent();
        sendIntent.setAction(Intent.ACTION_SEND);
        
        String shareText = message.getText();
        if (shareText == null) {
            if (message.getType() == ChatMessage.TYPE_IMAGE) {
                shareText = "[Shared Storyboard/Sketch Attachment]: " + message.getImageUri();
            } else if (message.getType() == ChatMessage.TYPE_VIDEO) {
                shareText = "[Shared Production Video]: " + message.getImageUri();
            } else if (message.getType() == ChatMessage.TYPE_AUDIO) {
                shareText = "[Voice Recording Note, duration " + message.getDuration() + "s]";
            } else if (message.getType() == ChatMessage.TYPE_STICKER) {
                shareText = "[Sticker Graphic Res ID]: " + message.getStickerResId();
            } else {
                shareText = "[Attachment]";
            }
        }
        
        sendIntent.putExtra(Intent.EXTRA_TEXT, shareText);
        sendIntent.setType("text/plain");
        Intent shareIntent = Intent.createChooser(sendIntent, "Share Message via");
        startActivity(shareIntent);
    }
}

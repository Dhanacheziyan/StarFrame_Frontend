package com.example.starframe;

import java.io.Serializable;

public class ChatMessage implements Serializable {
    public static final int TYPE_TEXT = 0;
    public static final int TYPE_IMAGE = 1;
    public static final int TYPE_BLOCKING_ASSET = 2;
    public static final int TYPE_AUDIO = 3;
    public static final int TYPE_VIDEO = 4;
    public static final int TYPE_STICKER = 5;

    private String text;
    private boolean isUser;
    private boolean isRead;
    private int type = TYPE_TEXT;
    
    // Attachment details
    private String imageUri;
    private String blockingPresetKey;
    private String blockingPresetTitle;
    private String senderName;
    
    // Audio details
    private int duration = 0; // Duration in seconds
    private boolean isPlaying = false;
    private int progress = 0; // Seekbar progress
    
    // Stickers
    private int stickerResId = 0;
    
    // Reactions and Quotes
    private String reactionEmoji = null;
    private String quotedMessageText = null;
    private String quotedMessageSender = null;

    // Standard constructor for text messages
    public ChatMessage(String text, boolean isUser) {
        this.text = text;
        this.isUser = isUser;
        this.isRead = false;
        this.type = TYPE_TEXT;
    }

    // Constructor for text messages with read status
    public ChatMessage(String text, boolean isUser, boolean isRead) {
        this.text = text;
        this.isUser = isUser;
        this.isRead = isRead;
        this.type = TYPE_TEXT;
    }

    // Constructor for group text messages
    public ChatMessage(String text, boolean isUser, String senderName) {
        this.text = text;
        this.isUser = isUser;
        this.isRead = false;
        this.senderName = senderName;
        this.type = TYPE_TEXT;
    }

    // Constructor for image & video media messages
    public ChatMessage(String mediaUri, boolean isUser, int type) {
        this.imageUri = mediaUri;
        this.isUser = isUser;
        this.isRead = false;
        this.type = type; // TYPE_IMAGE or TYPE_VIDEO
    }

    // Constructor for blocking asset messages
    public ChatMessage(String blockingPresetKey, String blockingPresetTitle, boolean isUser) {
        this.blockingPresetKey = blockingPresetKey;
        this.blockingPresetTitle = blockingPresetTitle;
        this.isUser = isUser;
        this.isRead = false;
        this.type = TYPE_BLOCKING_ASSET;
    }

    // Constructor for audio messages
    public ChatMessage(String audioPath, int duration, boolean isUser) {
        this.imageUri = audioPath; // Stored in imageUri field for simplicity
        this.duration = duration;
        this.isUser = isUser;
        this.isRead = false;
        this.type = TYPE_AUDIO;
    }

    // Constructor for sticker messages
    public ChatMessage(int stickerResId, boolean isUser) {
        this.stickerResId = stickerResId;
        this.isUser = isUser;
        this.isRead = false;
        this.type = TYPE_STICKER;
    }

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }

    public boolean isUser() { return isUser; }
    public boolean isRead() { return isRead; }
    public void setRead(boolean read) { this.isRead = read; }

    public int getType() { return type; }
    public void setType(int type) { this.type = type; }

    public String getImageUri() { return imageUri; }
    public void setImageUri(String imageUri) { this.imageUri = imageUri; }

    public String getBlockingPresetKey() { return blockingPresetKey; }
    public void setBlockingPresetKey(String blockingPresetKey) { this.blockingPresetKey = blockingPresetKey; }

    public String getBlockingPresetTitle() { return blockingPresetTitle; }
    public void setBlockingPresetTitle(String blockingPresetTitle) { this.blockingPresetTitle = blockingPresetTitle; }

    public String getSenderName() { return senderName; }
    public void setSenderName(String senderName) { this.senderName = senderName; }

    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }

    public boolean isPlaying() { return isPlaying; }
    public void setPlaying(boolean playing) { this.isPlaying = playing; }

    public int getProgress() { return progress; }
    public void setProgress(int progress) { this.progress = progress; }

    public int getStickerResId() { return stickerResId; }
    public void setStickerResId(int stickerResId) { this.stickerResId = stickerResId; }

    public String getReactionEmoji() { return reactionEmoji; }
    public void setReactionEmoji(String reactionEmoji) { this.reactionEmoji = reactionEmoji; }

    public String getQuotedMessageText() { return quotedMessageText; }
    public void setQuotedMessageText(String quotedMessageText) { this.quotedMessageText = quotedMessageText; }

    public String getQuotedMessageSender() { return quotedMessageSender; }
    public void setQuotedMessageSender(String quotedMessageSender) { this.quotedMessageSender = quotedMessageSender; }
}

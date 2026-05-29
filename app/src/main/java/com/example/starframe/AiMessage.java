package com.example.starframe;

public class AiMessage {
    private String text;
    private boolean isUser;

    public AiMessage(String text, boolean isUser) {
        this.text = text;
        this.isUser = isUser;
    }

    public String getText() { return text; }
    public boolean isUser() { return isUser; }
}

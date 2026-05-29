package com.example.starframe;

import java.io.Serializable;

public class Friend implements Serializable {
    private String name;
    private String phoneNumber;
    private String role;
    private int imageResId;
    private boolean isSelected = false;
    private boolean isMutual = false;
    private boolean isOnline = false;
    private String lastSeenTime = "";

    public Friend(String name, String phoneNumber, String role, int imageResId) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.role = role;
        this.imageResId = imageResId;
        this.isMutual = false;
    }

    public Friend(String name, String phoneNumber, String role, int imageResId, boolean isMutual) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.role = role;
        this.imageResId = imageResId;
        this.isMutual = isMutual;
    }

    public Friend(String name, String phoneNumber, String role, int imageResId, boolean isMutual, boolean isOnline, String lastSeenTime) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.role = role;
        this.imageResId = imageResId;
        this.isMutual = isMutual;
        this.isOnline = isOnline;
        this.lastSeenTime = lastSeenTime;
    }

    public boolean isMutual() { return isMutual; }
    public void setMutual(boolean mutual) { this.isMutual = mutual; }

    public String getName() { return name; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getRole() { return role; }
    public int getImageResId() { return imageResId; }
    
    public boolean isSelected() { return isSelected; }
    public void setSelected(boolean selected) { isSelected = selected; }

    public boolean isOnline() { return isOnline; }
    public void setOnline(boolean online) { this.isOnline = online; }

    public String getLastSeenTime() { return lastSeenTime; }
    public void setLastSeenTime(String lastSeenTime) { this.lastSeenTime = lastSeenTime; }
}

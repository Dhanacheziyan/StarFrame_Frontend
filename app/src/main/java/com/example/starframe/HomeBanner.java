package com.example.starframe;

public class HomeBanner {
    private final int imageResId;
    private final String badgeText;
    private final int badgeTextColor;
    private final String title;
    private final String subtitle;
    private final Class<?> targetActivity;
    private final String toastMessage;

    public HomeBanner(int imageResId, String badgeText, int badgeTextColor, String title, String subtitle, Class<?> targetActivity, String toastMessage) {
        this.imageResId = imageResId;
        this.badgeText = badgeText;
        this.badgeTextColor = badgeTextColor;
        this.title = title;
        this.subtitle = subtitle;
        this.targetActivity = targetActivity;
        this.toastMessage = toastMessage;
    }

    public int getImageResId() {
        return imageResId;
    }

    public String getBadgeText() {
        return badgeText;
    }

    public int getBadgeTextColor() {
        return badgeTextColor;
    }

    public String getTitle() {
        return title;
    }

    public String getSubtitle() {
        return subtitle;
    }

    public Class<?> getTargetActivity() {
        return targetActivity;
    }

    public String getToastMessage() {
        return toastMessage;
    }
}

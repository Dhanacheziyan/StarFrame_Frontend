package com.example.starframe;

import java.io.Serializable;

public class Project implements Serializable {
    private String title;
    private String description;
    private String credits;
    private int mediaResId;
    private boolean isVideo;

    public Project(String title, String description, String credits, int mediaResId, boolean isVideo) {
        this.title = title;
        this.description = description;
        this.credits = credits;
        this.mediaResId = mediaResId;
        this.isVideo = isVideo;
    }

    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getCredits() { return credits; }
    public int getMediaResId() { return mediaResId; }
    public boolean isVideo() { return isVideo; }
}

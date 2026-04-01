package com.example.starframe;

public class UploadReview {
    private String title;
    private String userInfo;
    private String date;

    public UploadReview(String title, String userInfo, String date) {
        this.title = title;
        this.userInfo = userInfo;
        this.date = date;
    }

    public String getTitle() { return title; }
    public String getUserInfo() { return userInfo; }
    public String getDate() { return date; }
}

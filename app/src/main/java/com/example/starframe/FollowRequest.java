package com.example.starframe;

public class FollowRequest {
    private String name;
    private int imageRes;

    public FollowRequest(String name, int imageRes) {
        this.name = name;
        this.imageRes = imageRes;
    }

    public String getName() { return name; }
    public int getImageRes() { return imageRes; }
}

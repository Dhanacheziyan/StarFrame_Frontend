package com.example.starframe;

import java.io.Serializable;
import java.util.List;
import java.util.ArrayList;

public class Professional implements Serializable {
    private String name;
    private String role;
    private float rating;
    private int reviewCount;
    private int imageResId;
    private boolean isApproved;
    private boolean isVerified;
    private boolean isPrivate;
    private int followStatus; // 0: None, 1: Requested, 2: Following
    private int worksCount;
    private int followersCount;
    private List<Project> projects;

    public Professional(String name, String role, float rating, int reviewCount, int imageResId, boolean isApproved, boolean isVerified, boolean isPrivate, int worksCount, int followersCount) {
        this.name = name;
        this.role = role;
        this.rating = rating;
        this.reviewCount = reviewCount;
        this.imageResId = imageResId;
        this.isApproved = isApproved;
        this.isVerified = isVerified;
        this.isPrivate = isPrivate;
        this.worksCount = worksCount;
        this.followersCount = followersCount;
        this.followStatus = 0;
        this.projects = new ArrayList<>();
    }

    public boolean isApproved() { return isApproved; }
    public boolean isVerified() { return isVerified; }
    public boolean isPrivate() { return isPrivate; }
    public int getFollowStatus() { return followStatus; }
    public void setFollowStatus(int followStatus) { this.followStatus = followStatus; }
    
    public int getWorksCount() { return worksCount; }
    public int getFollowersCount() { return followersCount; }
    public void setFollowersCount(int followersCount) { this.followersCount = followersCount; }

    public String getName() { return name; }
    public String getRole() { return role; }
    public float getRating() { return rating; }
    public int getReviewCount() { return reviewCount; }
    public int getImageResId() { return imageResId; }

    public List<Project> getProjects() { return projects; }
    public void addProject(Project project) { this.projects.add(project); }
}

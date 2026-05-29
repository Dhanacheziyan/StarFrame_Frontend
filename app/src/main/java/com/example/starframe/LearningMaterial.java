package com.example.starframe;

public class LearningMaterial {
    private String name;
    private String category;
    private String size;
    private String url;
    private String content;

    public LearningMaterial(String name, String category, String size, String url, String content) {
        this.name = name;
        this.category = category;
        this.size = size;
        this.url = url;
        this.content = content;
    }

    public String getName() { return name; }
    public String getCategory() { return category; }
    public String getSize() { return size; }
    public String getUrl() { return url; }
    public String getContent() { return content; }
}

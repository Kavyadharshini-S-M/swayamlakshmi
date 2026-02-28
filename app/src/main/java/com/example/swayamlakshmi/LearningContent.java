package com.example.swayamlakshmi;

public class LearningContent {
    private String title;
    private String description;
    private String category;
    private String language;

    public LearningContent() {}

    public LearningContent(String title, String description, String category, String language) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.language = language;
    }

    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getCategory() { return category; }
    public String getLanguage() { return language; }
}

package com.techiguru.newsapps;


public class Artical {
    private String title;
    private String description;
    private String urlToImage;
    private String url;

    // Constructor
    public Artical(String title, String description, String urlToImage, String url) {
        this.title = title;
        this.description = description;
        this.urlToImage = urlToImage;
        this.url = url;
    }

    // Getters
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getUrlToImage() { return urlToImage; }
    public String getUrl() { return url; }
}

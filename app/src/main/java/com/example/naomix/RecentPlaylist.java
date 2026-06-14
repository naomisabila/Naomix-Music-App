package com.example.naomix;

public class RecentPlaylist {
    private String title;
    private String subtitle;
    private int imageResId;

    public RecentPlaylist(String title, String subtitle, int imageResId) {
        this.title = title;
        this.subtitle = subtitle;
        this.imageResId = imageResId;
    }

    public String getTitle() { return title; }
    public String getSubtitle() { return subtitle; }
    public int getImageResId() { return imageResId; }
}
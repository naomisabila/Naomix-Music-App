package com.example.naomix;

import java.io.Serializable;

public class Song implements Serializable {
    private String title;
    private String artist;
    private int coverImage;
    private int audioFile;

    public Song(String title, String artist, int coverImage, int audioFile) {
        this.title = title;
        this.artist = artist;
        this.coverImage = coverImage;
        this.audioFile = audioFile;
    }

    public String getTitle() { return title; }
    public String getArtist() { return artist; }
    public int getCoverImage() { return coverImage; }
    public int getAudioFile() { return audioFile; }
}
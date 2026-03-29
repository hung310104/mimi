package com.example.miniproject;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import java.io.Serializable;

@Entity(tableName = "news_table")
public class News implements Serializable {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String title;
    private String description;
    private String imageUrl;
    private String content;

    public News(String title, String description, String imageUrl, String content) {
        this.title = title;
        this.description = description;
        this.imageUrl = imageUrl;
        this.content = content;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getImageUrl() { return imageUrl; }
    public String getContent() { return content; }
}
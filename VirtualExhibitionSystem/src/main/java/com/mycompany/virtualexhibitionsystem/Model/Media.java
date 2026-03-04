/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.virtualexhibitionsystem.Model;

import java.util.Date;

public class Media {
    private int mediaId;
    private String title;
    private String description;
    private String filePath;
    private Date uploadDate;
    private String mediaType;
    private int likes;
    private int userId;

    public Media(int mediaId, String title, String description,
                 String filePath, Date uploadDate, String mediaType) {
        this.mediaId = mediaId;
        this.title = title;
        this.description = description;
        this.filePath = filePath;
        this.uploadDate = uploadDate;
        this.mediaType = mediaType;
        this.likes = 0;
    }

    // Getters
    public int getMediaId() { return mediaId; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getFilePath() { return filePath; }
    public Date getUploadDate() { return uploadDate; }
    public String getMediaType() { return mediaType; }
    public int getLikes() { return likes; }
    public int getUserId() { return userId; }
    
    // 🔥 NEW: Setters
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setLikes(int likes) { this.likes = likes; }
    public void setUserId(int userId) { this.userId = userId; }
}
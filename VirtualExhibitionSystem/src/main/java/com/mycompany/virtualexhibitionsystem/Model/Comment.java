/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.virtualexhibitionsystem.Model;

import java.util.Date;

public class Comment {
    private int commentId;
    private String content;
    private Date commentDate;
    private int userId;
    private int mediaId;
    private String username;

    public Comment(int commentId, String content, Date commentDate, int userId, int mediaId) {
        this.commentId = commentId;
        this.content = content;
        this.commentDate = commentDate;
        this.userId = userId;
        this.mediaId = mediaId;
    }

    public int getCommentId() { return commentId; }
    public String getContent() { return content; }
    public Date getCommentDate() { return commentDate; }
    public int getUserId() { return userId; }
    public int getMediaId() { return mediaId; }
    public String getUsername() { return username; }
    
    public void setUsername(String username) { this.username = username; }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.virtualexhibitionsystem.Model;

import java.util.ArrayList;
import java.util.List;
import java.util.Date;
import java.util.HashMap;
import com.mycompany.virtualexhibitionsystem.Model.Category;
import java.util.Map;

public class LocalStorage {
    private static LocalStorage instance;
    private List<User> users;
    private List<Media> mediaList;
    private List<Comment> comments;
    private List<Category> categories;
    private int nextUserId = 3;
    private int nextMediaId = 1;
    private int nextCommentId = 1;
    private int nextCategoryId = 1;
    private Map<Integer, Integer> mediaCategories; // mediaId -> categoryId

    private LocalStorage() {
        users = new ArrayList<>();
        mediaList = new ArrayList<>();
        comments = new ArrayList<>();
        categories = new ArrayList<>();
        mediaCategories = new HashMap<>();
        
        initializeData();
    }

    public static LocalStorage getInstance() {
        if (instance == null) {
            instance = new LocalStorage();
        }
        return instance;
    }

    private void initializeData() {
        // إضافة المستخدمين الافتراضيين
        users.add(new User(1, "admin", "1234", "Admin"));
        users.add(new User(2, "artist", "1234", "Artist"));
        
        // إضافة تصنيفات افتراضية
        categories.add(new Category(nextCategoryId++, "Paintings"));
        categories.add(new Category(nextCategoryId++, "Sculptures"));
        categories.add(new Category(nextCategoryId++, "Photography"));
        categories.add(new Category(nextCategoryId++, "Digital Art"));
        
        // إضافة بعض الوسائط التجريبية
        Date now = new Date();
        Media media1 = new Media(nextMediaId++, "Sunset Painting", 
            "Beautiful sunset painting", "C:\\images\\sunset.jpg", now, "image");
        media1.setUserId(2);
        mediaList.add(media1);
        
        Media media2 = new Media(nextMediaId++, "Abstract Sculpture", 
            "Modern abstract sculpture", "C:\\images\\sculpture.jpg", now, "image");
        media2.setUserId(2);
        mediaList.add(media2);
    }

    // ========== Users Methods ==========
    public User login(String username, String password) {
        for (User user : users) {
            if (user.getUsername().equals(username) && 
                user.getPassword().equals(password)) {
                return user;
            }
        }
        return null;
    }

    public boolean register(String username, String password, String role) {
        for (User user : users) {
            if (user.getUsername().equals(username)) {
                return false;
            }
        }
        
        User newUser = new User(nextUserId++, username, password, role);
        users.add(newUser);
        return true;
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(users);
    }

    public void deleteUser(int userId) {
        users.removeIf(user -> user.getUserId() == userId);
    }

    public void updateUserRole(int userId, String newRole) {
        for (int i = 0; i < users.size(); i++) {
            User user = users.get(i);
            if (user.getUserId() == userId) {
                users.set(i, new User(userId, user.getUsername(), user.getPassword(), newRole));
                break;
            }
        }
    }

    // ========== Media Methods ==========
    public void addMedia(Media media) {
        mediaList.add(media);
    }

    public void saveMedia(String title, String desc, String path, String type, int userId) {
        Media media = new Media(nextMediaId++, title, desc, path, new Date(), type);
        media.setUserId(userId);
        mediaList.add(media);
    }

    public List<Media> getAllMedia() {
        return new ArrayList<>(mediaList);
    }

    public List<Media> getAllMediaFromDB() {
        return getAllMedia();
    }

    public void addLike(int mediaId) {
        for (Media media : mediaList) {
            if (media.getMediaId() == mediaId) {
                media.setLikes(media.getLikes() + 1);
                break;
            }
        }
    }

    public void addComment(String content, int userId, int mediaId) {
        Comment comment = new Comment(nextCommentId++, content, new Date(), userId, mediaId);
        comments.add(comment);
    }

    public List<Media> searchMedia(String keyword) {
        List<Media> result = new ArrayList<>();
        for (Media media : mediaList) {
            if (media.getTitle().toLowerCase().contains(keyword.toLowerCase()) ||
                (media.getDescription() != null && media.getDescription().toLowerCase().contains(keyword.toLowerCase()))) {
                result.add(media);
            }
        }
        return result;
    }

    public void deleteMedia(int mediaId) {
        mediaList.removeIf(media -> media.getMediaId() == mediaId);
        comments.removeIf(comment -> comment.getMediaId() == mediaId);
    }

    public Media getMediaById(int mediaId) {
        for (Media media : mediaList) {
            if (media.getMediaId() == mediaId) {
                return media;
            }
        }
        return null;
    }
    
    // 🔥 NEW: جلب وسائط مستخدم معين
    public List<Media> getMediaByUserId(int userId) {
        List<Media> userMedia = new ArrayList<>();
        for (Media media : mediaList) {
            if (media.getUserId() == userId) {
                userMedia.add(media);
            }
        }
        return userMedia;
    }
    
    // 🔥 NEW: تحديث وسيط
    public void updateMedia(int mediaId, String newTitle, String newDescription) {
        for (Media media : mediaList) {
            if (media.getMediaId() == mediaId) {
                media.setTitle(newTitle);
                media.setDescription(newDescription);
                System.out.println("✅ Media updated: " + mediaId + " - " + newTitle);
                break;
            }
        }
    }
    
    public List<Category> getAllCategories() {
        return new ArrayList<>(categories);
    }

    public void assignCategoryToMedia(int mediaId, int categoryId) {
        mediaCategories.put(mediaId, categoryId);
        System.out.println("✅ Category " + categoryId + " assigned to media " + mediaId);
    }

    public List<Media> getMediaByCategory(int categoryId) {
        List<Media> result = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : mediaCategories.entrySet()) {
            if (entry.getValue() == categoryId) {
                Media media = getMediaById(entry.getKey());
                if (media != null) {
                    result.add(media);
                }
            }
        }
        return result;
    }

    public Integer getMediaCategory(int mediaId) {
        return mediaCategories.get(mediaId);
    }

    // ========== Comment Methods ==========
    public List<Comment> getCommentsByMediaId(int mediaId) {
        List<Comment> mediaComments = new ArrayList<>();
        for (Comment comment : comments) {
            if (comment.getMediaId() == mediaId) {
                // إضافة اسم المستخدم
                for (User user : users) {
                    if (user.getUserId() == comment.getUserId()) {
                        Comment commentWithUsername = new Comment(
                            comment.getCommentId(),
                            comment.getContent(),
                            comment.getCommentDate(),
                            comment.getUserId(),
                            comment.getMediaId()
                        );
                        mediaComments.add(commentWithUsername);
                        break;
                    }
                }
            }
        }
        return mediaComments;
    }

    // ========== Category Methods ==========
    public void addCategory(String categoryName) {
        categories.add(new Category(nextCategoryId++, categoryName));
    }

//    public List<Category> getAllCategories() {
//        return new ArrayList<>(categories);
//    }

    public int getCount(String type) {
        switch (type.toLowerCase()) {
            case "users": return users.size();
            case "media": return mediaList.size();
            case "comments": return comments.size();
            default: return 0;
        }
    }
}
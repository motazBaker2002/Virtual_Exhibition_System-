/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import com.mycompany.virtualexhibitionsystem.Model.Media;
import com.mycompany.virtualexhibitionsystem.Model.LocalStorage;
import com.mycompany.virtualexhibitionsystem.Model.Comment;
import com.mycompany.virtualexhibitionsystem.Model.Category;
import java.util.List;
import javax.swing.JOptionPane;

public class MediaController {
    private LocalStorage storage;

    public MediaController() {
        storage = LocalStorage.getInstance();
    }

    public void addMedia(Media media) {
        storage.addMedia(media);
    }

    public List<Media> getAllMedia() {
        return storage.getAllMedia();
    }

    public List<Media> getAllMediaFromDB() {
        return storage.getAllMediaFromDB();
    }

    public void saveMedia(String title, String desc, String path, String type, int userId) {
        storage.saveMedia(title, desc, path, type, userId);
    }

    public void addLike(int mediaId) {
        storage.addLike(mediaId);
    }

    public void addComment(String content, int userId, int mediaId) {
        if (content == null || content.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Comment cannot be empty!");
            return;
        }
        storage.addComment(content, userId, mediaId);
    }

    public List<Media> searchMedia(String keyword) {
        return storage.searchMedia(keyword);
    }

    public void deleteMedia(int mediaId) {
        storage.deleteMedia(mediaId);
    }

    public void addCategory(String categoryName) {
        storage.addCategory(categoryName);
    }

    public Media getMediaById(int mediaId) {
        return storage.getMediaById(mediaId);
    }

    public List<Comment> getCommentsByMediaId(int mediaId) {
        return storage.getCommentsByMediaId(mediaId);
    }
    
    // 🔥 NEW: جلب وسائط مستخدم معين
    public List<Media> getMediaByUserId(int userId) {
        return storage.getMediaByUserId(userId);
    }
    
    // 🔥 NEW: تحديث وسيط
    public void updateMedia(int mediaId, String newTitle, String newDescription) {
        storage.updateMedia(mediaId, newTitle, newDescription);
    }
    
    // في MediaController.java أضف هذه الدوال

    public List<Category> getAllCategories() {
        return storage.getAllCategories();
    }

    public void assignCategoryToMedia(int mediaId, int categoryId) {
        storage.assignCategoryToMedia(mediaId, categoryId);
    }

    public List<Media> getMediaByCategory(int categoryId) {
        return storage.getMediaByCategory(categoryId);
    }
}
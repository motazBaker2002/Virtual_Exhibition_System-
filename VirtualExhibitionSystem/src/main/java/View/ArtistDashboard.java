/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;

import Controller.MediaController;
import com.mycompany.virtualexhibitionsystem.Model.Media;
import com.mycompany.virtualexhibitionsystem.Model.User;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class ArtistDashboard extends JFrame {
    private User currentUser;

    public ArtistDashboard(User user) {
        this.currentUser = user;

        setTitle("Artist Dashboard - " + user.getUsername());
        setSize(500, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(7, 1, 15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JButton galleryBtn = new JButton("🖼️ View Gallery");
        JButton uploadBtn = new JButton("📤 Upload Media");
        JButton editBtn = new JButton("✏️ Edit Own Media");
        JButton deleteBtn = new JButton("🗑️ Delete Own Media");
        JButton categoryBtn = new JButton("🏷️ Assign Category");
        JButton statsBtn = new JButton("📊 Statistics");
        JButton logoutBtn = new JButton("🚪 Logout");

        panel.add(galleryBtn);
        panel.add(uploadBtn);
        panel.add(editBtn);
        panel.add(deleteBtn);
        panel.add(categoryBtn);
        panel.add(statsBtn);
        panel.add(logoutBtn);

        add(panel);

        // Gallery
        galleryBtn.addActionListener(e -> {
            JFrame galleryFrame = new JFrame("Virtual Gallery");
            galleryFrame.setSize(900, 600);
            galleryFrame.setLocationRelativeTo(null);
            galleryFrame.add(new GalleryView());
            galleryFrame.setVisible(true);
        });

        // Upload
        uploadBtn.addActionListener(e -> new UploadMediaView(currentUser.getUserId()));

        // 🔥 EDIT BUTTON - محدث
        editBtn.addActionListener(e -> {
            MediaController controller = new MediaController();
            List<Media> userMedia = controller.getMediaByUserId(currentUser.getUserId());
            
            if (userMedia.isEmpty()) {
                JOptionPane.showMessageDialog(
                    this,
                    "📭 You haven't uploaded any media yet!\n\nPlease upload media first.",
                    "No Media Found",
                    JOptionPane.INFORMATION_MESSAGE
                );
                return;
            }
            
            // إنشاء قائمة بالوسائط للاختيار
            String[] mediaOptions = new String[userMedia.size()];
            for (int i = 0; i < userMedia.size(); i++) {
                Media m = userMedia.get(i);
                mediaOptions[i] = m.getTitle() + " (Likes: " + m.getLikes() + ")";
            }
            
            String selected = (String) JOptionPane.showInputDialog(
                this,
                "🎨 Select media to edit:",
                "Edit Media",
                JOptionPane.QUESTION_MESSAGE,
                null,
                mediaOptions,
                mediaOptions[0]
            );
            
            if (selected != null) {
                // استخراج العنوان الأصلي من الاختيار
                String selectedTitle = selected.split(" \\(")[0];
                
                for (Media media : userMedia) {
                    if (media.getTitle().equals(selectedTitle)) {
                        new EditMediaView(media);
                        break;
                    }
                }
            }
        });

        // في ArtistDashboard.java، استبدل حدث deleteBtn بهذا الكود:

        deleteBtn.addActionListener(e -> {
            MediaController controller = new MediaController();
            List<Media> userMedia = controller.getMediaByUserId(currentUser.getUserId());

            if (userMedia.isEmpty()) {
                JOptionPane.showMessageDialog(
                    this,
                    "📭 You haven't uploaded any media yet!",
                    "No Media Found",
                    JOptionPane.INFORMATION_MESSAGE
                );
                return;
            }

            String[] mediaOptions = new String[userMedia.size()];
            for (int i = 0; i < userMedia.size(); i++) {
                Media m = userMedia.get(i);
                mediaOptions[i] = m.getTitle() + " (Likes: " + m.getLikes() + ")";
            }

            String selected = (String) JOptionPane.showInputDialog(
                this,
                "🗑️ Select media to delete:",
                "Delete Media",
                JOptionPane.WARNING_MESSAGE,
                null,
                mediaOptions,
                mediaOptions[0]
            );

            if (selected != null) {
                String selectedTitle = selected.split(" \\(")[0];

                for (Media media : userMedia) {
                    if (media.getTitle().equals(selectedTitle)) {
                        int confirm = JOptionPane.showConfirmDialog(
                            this,
                            "⚠️ Are you sure you want to delete:\n\n" +
                            "Title: " + media.getTitle() + "\n" +
                            "Likes: " + media.getLikes() + "\n\n" +
                            "This action cannot be undone!",
                            "Confirm Delete",
                            JOptionPane.YES_NO_OPTION,
                            JOptionPane.WARNING_MESSAGE
                        );

                        if (confirm == JOptionPane.YES_OPTION) {
                            controller.deleteMedia(media.getMediaId());
                            JOptionPane.showMessageDialog(
                                this,
                                "✅ Media deleted successfully!",
                                "Deleted",
                                JOptionPane.INFORMATION_MESSAGE
                            );
                        }
                        break;
                    }
                }
            }
        });

        // Category
        categoryBtn.addActionListener(e -> {
            new AssignCategoryView(currentUser.getUserId());
        });

        // Statistics
        statsBtn.addActionListener(e -> new StatisticsView());

        // Logout
        logoutBtn.addActionListener(e -> {
            new LoginView();
            dispose();
        });

        setVisible(true);
    }
}
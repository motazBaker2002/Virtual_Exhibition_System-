/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;

import Controller.MediaController;
import com.mycompany.virtualexhibitionsystem.Model.Comment;
import com.mycompany.virtualexhibitionsystem.Model.Media;
import com.mycompany.virtualexhibitionsystem.Model.User;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MediaDetailsView extends JFrame {
    private int currentUserId = 1; // هذا مؤقت، سيتم تمرير userId المستخدم الحالي

    public MediaDetailsView(int mediaId, String imagePath) {
        setTitle("Media Details");
        setSize(700, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        MediaController controller = new MediaController();
        Media media = controller.getMediaById(mediaId);
        
        if (media == null) {
            JOptionPane.showMessageDialog(this, "Media not found!");
            dispose();
            return;
        }

        // صورة
        JLabel imageLabel = new JLabel();
        try {
            ImageIcon image = new ImageIcon(imagePath);
            Image scaledImage = image.getImage().getScaledInstance(400, 300, Image.SCALE_SMOOTH);
            imageLabel.setIcon(new ImageIcon(scaledImage));
        } catch (Exception e) {
            imageLabel.setText("Image not found: " + imagePath);
        }
        imageLabel.setHorizontalAlignment(JLabel.CENTER);

        // معلومات
        JPanel infoPanel = new JPanel(new GridLayout(2, 1));
        infoPanel.add(new JLabel("Title: " + media.getTitle(), JLabel.CENTER));
        infoPanel.add(new JLabel("Description: " + media.getDescription(), JLabel.CENTER));

        // منطقة التعليقات
        JPanel commentsPanel = new JPanel();
        commentsPanel.setLayout(new BoxLayout(commentsPanel, BoxLayout.Y_AXIS));
        commentsPanel.setBorder(BorderFactory.createTitledBorder("Comments"));

        List<Comment> comments = controller.getCommentsByMediaId(mediaId);
        for (Comment comment : comments) {
            JLabel commentLabel = new JLabel("User " + comment.getUserId() + ": " + comment.getContent());
            commentLabel.setBorder(BorderFactory.createEtchedBorder());
            commentsPanel.add(commentLabel);
        }

        JScrollPane commentsScroll = new JScrollPane(commentsPanel);
        commentsScroll.setPreferredSize(new Dimension(300, 150));

        // أزرار التحكم
        JPanel bottomPanel = new JPanel(new BorderLayout());

        JPanel actionPanel = new JPanel(new FlowLayout());
        JButton likeBtn = new JButton("Like ❤️ (" + media.getLikes() + ")");
        JTextArea commentArea = new JTextArea(3, 30);
        JButton commentBtn = new JButton("Add Comment");

        actionPanel.add(likeBtn);
        actionPanel.add(new JScrollPane(commentArea));
        actionPanel.add(commentBtn);

        bottomPanel.add(commentsScroll, BorderLayout.CENTER);
        bottomPanel.add(actionPanel, BorderLayout.SOUTH);

        // إضافة المكونات
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(imageLabel, BorderLayout.CENTER);
        topPanel.add(infoPanel, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);
        add(bottomPanel, BorderLayout.CENTER);

        // أحداث
        likeBtn.addActionListener(e -> {
            controller.addLike(mediaId);
            likeBtn.setText("Like ❤️ (" + (media.getLikes() + 1) + ")");
            JOptionPane.showMessageDialog(this, "Liked!");
        });

        commentBtn.addActionListener(e -> {
            String comment = commentArea.getText().trim();
            if (!comment.isEmpty()) {
                controller.addComment(comment, currentUserId, mediaId);
                JOptionPane.showMessageDialog(this, "Comment Added!");
                commentArea.setText("");
                // إعادة تحميل التعليقات
                dispose();
                new MediaDetailsView(mediaId, imagePath);
            }
        });

        setVisible(true);
    }
}
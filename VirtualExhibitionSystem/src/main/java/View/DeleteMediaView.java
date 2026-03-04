/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;

import Controller.MediaController;
import com.mycompany.virtualexhibitionsystem.Model.Media;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class DeleteMediaView extends JFrame {
    private JComboBox<String> mediaCombo;
    private JLabel previewLabel;
    private JLabel infoLabel;
    private List<Media> userMedia;
    private int currentUserId;
    
    public DeleteMediaView(int userId) {
        this.currentUserId = userId;
        
        setTitle("🗑️ Delete Own Media");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        
        setLayout(new BorderLayout(10, 10));
        
        MediaController controller = new MediaController();
        userMedia = controller.getMediaByUserId(userId);
        
        // اللوحة العلوية - اختيار الوسيط
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBorder(BorderFactory.createTitledBorder("Select Media to Delete"));
        
        String[] mediaTitles = new String[userMedia.size()];
        for (int i = 0; i < userMedia.size(); i++) {
            mediaTitles[i] = userMedia.get(i).getTitle();
        }
        
        mediaCombo = new JComboBox<>(mediaTitles);
        mediaCombo.addActionListener(e -> updatePreview());
        
        topPanel.add(mediaCombo, BorderLayout.CENTER);
        
        // اللوحة الوسطى - معاينة ومعلومات
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBorder(BorderFactory.createTitledBorder("Media Details"));
        
        previewLabel = new JLabel();
        previewLabel.setHorizontalAlignment(JLabel.CENTER);
        
        infoLabel = new JLabel();
        infoLabel.setHorizontalAlignment(JLabel.CENTER);
        
        centerPanel.add(previewLabel, BorderLayout.CENTER);
        centerPanel.add(infoLabel, BorderLayout.SOUTH);
        
        // اللوحة السفلية - أزرار
        JPanel bottomPanel = new JPanel(new FlowLayout());
        
        JButton deleteBtn = new JButton("🗑️ Delete Selected");
        deleteBtn.setBackground(new Color(244, 67, 54));
        deleteBtn.setForeground(Color.WHITE);
        deleteBtn.setFont(new Font("Arial", Font.BOLD, 14));
        
        JButton cancelBtn = new JButton("❌ Cancel");
        cancelBtn.setFont(new Font("Arial", Font.BOLD, 14));
        
        bottomPanel.add(deleteBtn);
        bottomPanel.add(cancelBtn);
        
        // إضافة كل شيء للنافذة
        add(topPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
        
        // عرض أول وسيط
        if (!userMedia.isEmpty()) {
            updatePreview();
        }
        
        // أحداث الأزرار
        deleteBtn.addActionListener(e -> {
            int index = mediaCombo.getSelectedIndex();
            if (index >= 0) {
                Media selected = userMedia.get(index);
                
                int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "⚠️ Are you sure you want to delete:\n\n" +
                    "Title: " + selected.getTitle() + "\n" +
                    "Description: " + selected.getDescription() + "\n" +
                    "Likes: " + selected.getLikes() + "\n\n" +
                    "This action cannot be undone!",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
                );
                
                if (confirm == JOptionPane.YES_OPTION) {
                    controller.deleteMedia(selected.getMediaId());
                    JOptionPane.showMessageDialog(
                        this,
                        "✅ Media deleted successfully!",
                        "Deleted",
                        JOptionPane.INFORMATION_MESSAGE
                    );
                    dispose();
                }
            }
        });
        
        cancelBtn.addActionListener(e -> dispose());
        
        setVisible(true);
    }
    
    private void updatePreview() {
        int index = mediaCombo.getSelectedIndex();
        if (index >= 0) {
            Media media = userMedia.get(index);
            
            // تحديث المعاينة
            try {
                ImageIcon icon = new ImageIcon(media.getFilePath());
                Image scaled = icon.getImage().getScaledInstance(300, 200, Image.SCALE_SMOOTH);
                previewLabel.setIcon(new ImageIcon(scaled));
            } catch (Exception e) {
                previewLabel.setIcon(null);
                previewLabel.setText("⚠️ Image not found");
            }
            
            // تحديث المعلومات
            infoLabel.setText(
                "<html><div style='text-align: center;'>" +
                "Title: " + media.getTitle() + "<br>" +
                "Type: " + media.getMediaType() + " | " +
                "Likes: " + media.getLikes() +
                "</div></html>"
            );
        }
    }
}
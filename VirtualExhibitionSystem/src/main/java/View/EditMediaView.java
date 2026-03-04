/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;

import Controller.MediaController;
import com.mycompany.virtualexhibitionsystem.Model.Media;
import javax.swing.*;
import java.awt.*;

public class EditMediaView extends JFrame {
    
    public EditMediaView(Media media) {
        setTitle("✏️ Edit Media - " + media.getTitle());
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        
        setLayout(new BorderLayout(10, 10));
        
        // ✅ لوحة المعاينة
        JPanel previewPanel = new JPanel(new BorderLayout());
        previewPanel.setBorder(BorderFactory.createTitledBorder("Preview"));
        
        JLabel imageLabel = new JLabel();
        imageLabel.setHorizontalAlignment(JLabel.CENTER);
        
        try {
            ImageIcon icon = new ImageIcon(media.getFilePath());
            Image scaledImage = icon.getImage().getScaledInstance(300, 200, Image.SCALE_SMOOTH);
            imageLabel.setIcon(new ImageIcon(scaledImage));
        } catch (Exception e) {
            imageLabel.setText("⚠️ Image not found: " + media.getFilePath());
            imageLabel.setForeground(Color.RED);
        }
        
        previewPanel.add(imageLabel, BorderLayout.CENTER);
        
        // ✅ لوحة التعديل
        JPanel editPanel = new JPanel(new GridBagLayout());
        editPanel.setBorder(BorderFactory.createTitledBorder("Edit Information"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // عنوان
        gbc.gridx = 0;
        gbc.gridy = 0;
        editPanel.add(new JLabel("Title:"), gbc);
        
        JTextField titleField = new JTextField(media.getTitle(), 20);
        gbc.gridx = 1;
        editPanel.add(titleField, gbc);
        
        // وصف
        gbc.gridx = 0;
        gbc.gridy = 1;
        editPanel.add(new JLabel("Description:"), gbc);
        
        JTextArea descArea = new JTextArea(media.getDescription(), 5, 20);
        descArea.setLineWrap(true);
        JScrollPane descScroll = new JScrollPane(descArea);
        gbc.gridx = 1;
        editPanel.add(descScroll, gbc);
        
        // معلومات إضافية
        gbc.gridx = 0;
        gbc.gridy = 2;
        editPanel.add(new JLabel("Type:"), gbc);
        
        JLabel typeLabel = new JLabel(media.getMediaType());
        gbc.gridx = 1;
        editPanel.add(typeLabel, gbc);
        
        gbc.gridx = 0;
        gbc.gridy = 3;
        editPanel.add(new JLabel("Likes:"), gbc);
        
        JLabel likesLabel = new JLabel(String.valueOf(media.getLikes()));
        gbc.gridx = 1;
        editPanel.add(likesLabel, gbc);
        
        // ✅ أزرار التحكم
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        
        JButton saveBtn = new JButton("💾 Save Changes");
        saveBtn.setBackground(new Color(76, 175, 80));
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setFont(new Font("Arial", Font.BOLD, 14));
        
        JButton cancelBtn = new JButton("❌ Cancel");
        cancelBtn.setBackground(new Color(244, 67, 54));
        cancelBtn.setForeground(Color.WHITE);
        cancelBtn.setFont(new Font("Arial", Font.BOLD, 14));
        
        buttonPanel.add(saveBtn);
        buttonPanel.add(cancelBtn);
        
        // ✅ إضافة كل شيء للنافذة
        add(previewPanel, BorderLayout.NORTH);
        add(editPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
        
        // ✅ أحداث الأزرار
        saveBtn.addActionListener(e -> {
            String newTitle = titleField.getText().trim();
            String newDesc = descArea.getText().trim();
            
            if (newTitle.isEmpty()) {
                JOptionPane.showMessageDialog(
                    this,
                    "⚠️ Title cannot be empty!",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
                );
                return;
            }
            
            int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to save changes?",
                "Confirm Edit",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
            );
            
            if (confirm == JOptionPane.YES_OPTION) {
                MediaController controller = new MediaController();
                controller.updateMedia(media.getMediaId(), newTitle, newDesc);
                
                JOptionPane.showMessageDialog(
                    this,
                    "✅ Media updated successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
                );
                dispose();
            }
        });
        
        cancelBtn.addActionListener(e -> dispose());
        
        setVisible(true);
    }
}
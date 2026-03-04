/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;

import Controller.MediaController;
import com.mycompany.virtualexhibitionsystem.Model.Category;
import com.mycompany.virtualexhibitionsystem.Model.Media;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class AssignCategoryView extends JFrame {
    private JComboBox<String> mediaCombo;
    private JComboBox<String> categoryCombo;
    private List<Media> userMedia;
    private List<Category> categories;
    private int currentUserId;
    
    public AssignCategoryView(int userId) {
        this.currentUserId = userId;
        
        setTitle("🏷️ Assign Category to Media");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        
        setLayout(new BorderLayout(10, 10));
        
        MediaController controller = new MediaController();
        userMedia = controller.getMediaByUserId(userId);
        categories = controller.getAllCategories();
        
        // لوحة اختيار الوسيط
        JPanel mediaPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        mediaPanel.setBorder(BorderFactory.createTitledBorder("Select Media"));
        
        String[] mediaTitles = new String[userMedia.size()];
        for (int i = 0; i < userMedia.size(); i++) {
            mediaTitles[i] = userMedia.get(i).getTitle();
        }
        mediaCombo = new JComboBox<>(mediaTitles);
        mediaPanel.add(new JLabel("Media:"));
        mediaPanel.add(mediaCombo);
        
        // لوحة اختيار التصنيف
        JPanel categoryPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        categoryPanel.setBorder(BorderFactory.createTitledBorder("Select Category"));
        
        String[] categoryNames = new String[categories.size()];
        for (int i = 0; i < categories.size(); i++) {
            categoryNames[i] = categories.get(i).getCategoryName();
        }
        categoryCombo = new JComboBox<>(categoryNames);
        categoryPanel.add(new JLabel("Category:"));
        categoryPanel.add(categoryCombo);
        
        // لوحة الأزرار
        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        JButton assignBtn = new JButton("✅ Assign Category");
        assignBtn.setBackground(new Color(76, 175, 80));
        assignBtn.setForeground(Color.WHITE);
        
        JButton cancelBtn = new JButton("❌ Cancel");
        cancelBtn.setBackground(new Color(244, 67, 54));
        cancelBtn.setForeground(Color.WHITE);
        
        buttonPanel.add(assignBtn);
        buttonPanel.add(cancelBtn);
        
        // ترتيب اللوحات
        JPanel centerPanel = new JPanel(new GridLayout(2, 1, 10, 10));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        centerPanel.add(mediaPanel);
        centerPanel.add(categoryPanel);
        
        add(centerPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
        
        // أحداث الأزرار
        assignBtn.addActionListener(e -> {
            int mediaIndex = mediaCombo.getSelectedIndex();
            int categoryIndex = categoryCombo.getSelectedIndex();
            
            if (mediaIndex >= 0 && categoryIndex >= 0) {
                Media selectedMedia = userMedia.get(mediaIndex);
                Category selectedCategory = categories.get(categoryIndex);
                
                controller.assignCategoryToMedia(
                    selectedMedia.getMediaId(),
                    selectedCategory.getCategoryId()  // محتاجين نضيف categoryId في كلاس Category
                );
                
                JOptionPane.showMessageDialog(
                    this,
                    "✅ Category '" + selectedCategory.getCategoryName() + 
                    "' assigned to '" + selectedMedia.getTitle() + "'",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
                );
                dispose();
            }
        });
        
        cancelBtn.addActionListener(e -> dispose());
        
        // التحقق من وجود وسائط
        if (userMedia.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "📭 You don't have any media to categorize!\n\nPlease upload media first.",
                "No Media",
                JOptionPane.WARNING_MESSAGE
            );
            dispose();
        }
        
        setVisible(true);
    }
}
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

public class GalleryView extends JPanel {
    
    private JPanel gridPanel;
    private MediaController controller;

    public GalleryView() {
        controller = new MediaController();
        
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        // ========== هنا نضيف شريط التصنيفات ==========
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(240, 240, 240));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel filterLabel = new JLabel("Filter by Category: ");
        filterLabel.setFont(new Font("Arial", Font.BOLD, 14));

        // ✅ إنشاء قائمة التصنيفات
        JComboBox<String> categoryFilter = new JComboBox<>();
        categoryFilter.setFont(new Font("Arial", Font.PLAIN, 14));
        categoryFilter.setPreferredSize(new Dimension(200, 30));
        
        // جلب التصنيفات من الـ Controller
        List<Category> categories = controller.getAllCategories();
        
        // إضافة خيار "All" أولاً
        categoryFilter.addItem("📁 All Categories");
        
        // إضافة التصنيفات الموجودة
        for (Category cat : categories) {
            categoryFilter.addItem("🏷️ " + cat.getCategoryName());
        }

        // ترتيب العناصر في الشريط العلوي
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        filterPanel.setBackground(new Color(240, 240, 240));
        filterPanel.add(filterLabel);
        filterPanel.add(categoryFilter);
        
        topPanel.add(filterPanel, BorderLayout.WEST);

        // ✅ حدث تغيير التصنيف
        categoryFilter.addActionListener(e -> {
            String selected = (String) categoryFilter.getSelectedItem();
            
            if (selected != null) {
                if (selected.equals("📁 All Categories")) {
                    // عرض كل الوسائط
                    updateGallery(controller.getAllMedia());
                } else {
                    // إزالة الأيقونة من النص للحصول على اسم التصنيف
                    String categoryName = selected.replace("🏷️ ", "");
                    
                    // البحث عن التصنيف المختار
                    for (Category cat : categories) {
                        if (cat.getCategoryName().equals(categoryName)) {
                            // عرض وسائط التصنيف المختار
                            List<Media> filtered = controller.getMediaByCategory(cat.getCategoryId());
                            updateGallery(filtered);
                            break;
                        }
                    }
                }
            }
        });

        // ========== شبكة عرض الوسائط ==========
        gridPanel = new JPanel();
        gridPanel.setLayout(new GridLayout(0, 3, 15, 15));
        gridPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        gridPanel.setBackground(Color.WHITE);

        // عرض كل الوسائط في البداية
        List<Media> mediaList = controller.getAllMedia();
        for (Media m : mediaList) {
            gridPanel.add(createCard(m));
        }

        JScrollPane scroll = new JScrollPane(gridPanel);
        
        // إضافة المكونات للنافذة
        add(topPanel, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
    }

    // ✅ دالة تحديث المعرض (بتجدد المحتوى حسب التصنيف المختار)
    private void updateGallery(List<Media> mediaToShow) {
        gridPanel.removeAll(); // إزالة المحتوى القديم
        
        for (Media m : mediaToShow) {
            gridPanel.add(createCard(m));
        }
        
        gridPanel.revalidate(); // تحديث الواجهة
        gridPanel.repaint();
    }

    // ✅ دالة إضافة دالة getCategoryByName (إذا مش موجودة)
    private Category getCategoryByName(String name, List<Category> categories) {
        for (Category cat : categories) {
            if (cat.getCategoryName().equals(name)) {
                return cat;
            }
        }
        return null;
    }

    private JPanel createCard(Media media) {
        JPanel card = new JPanel();
        card.setLayout(new BorderLayout());
        card.setBackground(new Color(245, 245, 245));
        card.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        try {
            ImageIcon icon = new ImageIcon(media.getFilePath());
            Image img = icon.getImage().getScaledInstance(200, 150, Image.SCALE_SMOOTH);
            JLabel imageLabel = new JLabel(new ImageIcon(img));
            imageLabel.setHorizontalAlignment(JLabel.CENTER);
            card.add(imageLabel, BorderLayout.CENTER);
        } catch (Exception e) {
            JLabel errorLabel = new JLabel("Image not found", JLabel.CENTER);
            errorLabel.setForeground(Color.RED);
            card.add(errorLabel, BorderLayout.CENTER);
        }

        JLabel titleLabel = new JLabel(media.getTitle(), JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));

        JButton viewBtn = new JButton("🔍 View");
        viewBtn.addActionListener(e ->
                new MediaDetailsView(
                        media.getMediaId(),
                        media.getFilePath()
                )
        );

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(viewBtn, BorderLayout.SOUTH);

        return card;
    }
}
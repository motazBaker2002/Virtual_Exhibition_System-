/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;

import javax.swing.*;
import java.awt.*;

public class AdminDashboard extends JFrame {

    public AdminDashboard() {
        setTitle("Admin Dashboard");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // تعريف panel هنا
        JPanel panel = new JPanel(new GridLayout(6, 1, 15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JButton manageMediaBtn = new JButton("Manage Media");
        JButton manageUsersBtn = new JButton("Manage Users");
        JButton manageCategoriesBtn = new JButton("Manage Categories");
        JButton statsBtn = new JButton("System Statistics");
        JButton logoutBtn = new JButton("Logout");

        panel.add(manageMediaBtn);
        panel.add(manageUsersBtn);
        panel.add(manageCategoriesBtn);
        panel.add(statsBtn);
        panel.add(logoutBtn);

        manageMediaBtn.addActionListener(e -> new AdminMediaManager());
        manageUsersBtn.addActionListener(e -> new AdminUserManager());
        manageCategoriesBtn.addActionListener(e -> new CategoryManager());
        statsBtn.addActionListener(e -> new StatisticsView());
        logoutBtn.addActionListener(e -> {
            new LoginView();
            dispose();
        });

        add(panel);
        setVisible(true);
    }
}
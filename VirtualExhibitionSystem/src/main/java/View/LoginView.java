/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;

import Controller.UserController;
import com.mycompany.virtualexhibitionsystem.Model.User;
import javax.swing.*;
import java.awt.*;

public class LoginView extends JFrame {
    public LoginView() {
        setTitle("Virtual Exhibition System - Login");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JTextField usernameField = new JTextField();
        JPasswordField passwordField = new JPasswordField();
        JComboBox<String> roleBox = new JComboBox<>(new String[]{"Admin", "Artist"});
        JButton loginBtn = new JButton("Login");
        JButton registerBtn = new JButton("Register");

        panel.add(new JLabel("Username:"));
        panel.add(usernameField);
        panel.add(new JLabel("Password:"));
        panel.add(passwordField);
        panel.add(new JLabel("Role:"));
        panel.add(roleBox);
        panel.add(loginBtn);
        panel.add(registerBtn);

        add(panel);

        loginBtn.addActionListener(e -> {
            UserController controller = new UserController();
            User user = controller.login(
                usernameField.getText(),
                new String(passwordField.getPassword()),
                roleBox.getSelectedItem().toString()
            );

            if (user != null) {
                if (user.getRole().equals("Admin")) {
                    new AdminDashboard();
                } else {
                    new ArtistDashboard(user);
                }
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Login!");
            }
        });

        registerBtn.addActionListener(e -> {
            String username = JOptionPane.showInputDialog(this, "Enter username:");
            if (username != null && !username.trim().isEmpty()) {
                String password = JOptionPane.showInputDialog(this, "Enter password:");
                if (password != null && !password.trim().isEmpty()) {
                    String role = (String) JOptionPane.showInputDialog(
                        this, "Select role:", "Register",
                        JOptionPane.QUESTION_MESSAGE, null,
                        new String[]{"Artist", "Admin"}, "Artist"
                    );
                    
                    if (role != null) {
                        UserController controller = new UserController();
                        if (controller.register(username, password, role)) {
                            JOptionPane.showMessageDialog(this, "Registration successful!");
                        } else {
                            JOptionPane.showMessageDialog(this, "Username already exists!");
                        }
                    }
                }
            }
        });

        setVisible(true);
    }
}
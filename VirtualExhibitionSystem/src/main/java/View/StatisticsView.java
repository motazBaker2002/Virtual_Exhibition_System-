/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;

import com.mycompany.virtualexhibitionsystem.Model.LocalStorage;
import javax.swing.*;
import java.awt.*;

public class StatisticsView extends JFrame {
    private LocalStorage storage;

    public StatisticsView() {
        storage = LocalStorage.getInstance();

        setTitle("System Statistics");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 1, 10, 10));

        JLabel usersLabel = new JLabel("Users: " + storage.getCount("users"), JLabel.CENTER);
        JLabel mediaLabel = new JLabel("Media: " + storage.getCount("media"), JLabel.CENTER);
        JLabel commentsLabel = new JLabel("Comments: " + storage.getCount("comments"), JLabel.CENTER);
        JButton refreshBtn = new JButton("Refresh");

        usersLabel.setFont(new Font("Arial", Font.BOLD, 18));
        mediaLabel.setFont(new Font("Arial", Font.BOLD, 18));
        commentsLabel.setFont(new Font("Arial", Font.BOLD, 18));

        add(usersLabel);
        add(mediaLabel);
        add(commentsLabel);
        add(refreshBtn);

        refreshBtn.addActionListener(e -> {
            usersLabel.setText("Users: " + storage.getCount("users"));
            mediaLabel.setText("Media: " + storage.getCount("media"));
            commentsLabel.setText("Comments: " + storage.getCount("comments"));
        });

        setVisible(true);
    }
}
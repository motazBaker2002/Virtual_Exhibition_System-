/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;

import Controller.MediaController;
import javax.swing.*;
import java.awt.*;
import java.io.File;

public class UploadMediaView extends JFrame {
    private JTextField titleField;
    private JTextArea descArea;
    private JLabel fileLabel;
    private File selectedFile;
    private int userId;

    public UploadMediaView(int userId) {
        this.userId = userId;

        setTitle("Upload Media");
        setSize(400, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel panel = new JPanel(new GridLayout(6, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        titleField = new JTextField();
        descArea = new JTextArea(3, 20);
        JButton chooseBtn = new JButton("Choose File");
        JButton uploadBtn = new JButton("Upload");
        fileLabel = new JLabel("No file selected");

        panel.add(new JLabel("Title:"));
        panel.add(titleField);
        panel.add(new JLabel("Description:"));
        panel.add(new JScrollPane(descArea));
        panel.add(chooseBtn);
        panel.add(fileLabel);
        panel.add(uploadBtn);

        add(panel, BorderLayout.CENTER);

        chooseBtn.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                selectedFile = chooser.getSelectedFile();
                fileLabel.setText(selectedFile.getName());
            }
        });

        uploadBtn.addActionListener(e -> {
            if (titleField.getText().isEmpty() || selectedFile == null) {
                JOptionPane.showMessageDialog(this, "Fill all fields!");
                return;
            }

            MediaController mc = new MediaController();
            mc.saveMedia(
                titleField.getText(),
                descArea.getText(),
                selectedFile.getAbsolutePath(),
                "image",
                userId
            );

            JOptionPane.showMessageDialog(this, "Uploaded Successfully!");
            dispose();
        });
        
        // أضف رسالة تأكيد بعد الرفع
uploadBtn.addActionListener(e -> {
    if (titleField.getText().isEmpty() || selectedFile == null) {
        JOptionPane.showMessageDialog(this, "⚠️ Fill all fields!");
        return;
    }

    MediaController mc = new MediaController();
        mc.saveMedia(
            titleField.getText(),
            descArea.getText(),
            selectedFile.getAbsolutePath(),
            "image",
            userId
        );

        JOptionPane.showMessageDialog(
            this, 
            "✅ Media uploaded successfully!\n\nTitle: " + titleField.getText(),
            "Upload Complete",
            JOptionPane.INFORMATION_MESSAGE
        );
        dispose();
    });

        setVisible(true);
    }
}
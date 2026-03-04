/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;
import Controller.MediaController;

import javax.swing.*;
import java.awt.*;

public class CategoryManager extends JFrame {

    public CategoryManager(){

        setTitle("Manage Categories");
        setSize(400,250);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(4,1,10,10));

        JTextField nameField = new JTextField();
        JButton addBtn = new JButton("Add Category");

        add(new JLabel("Category Name:",JLabel.CENTER));
        add(nameField);
        add(addBtn);

        addBtn.addActionListener(e -> {

            if(nameField.getText().isEmpty()){
                JOptionPane.showMessageDialog(this,"Enter Name!");
                return;
            }

            new MediaController().addCategory(nameField.getText());
            JOptionPane.showMessageDialog(this,"Category Added!");
            nameField.setText("");
        });

        setVisible(true);
    }    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;

import Controller.UserController;
import com.mycompany.virtualexhibitionsystem.Model.User;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AdminUserManager extends JFrame {

    public AdminUserManager(){

        setTitle("Manage Users");
        setSize(600,400);
        setLocationRelativeTo(null);

        String[] columns = {"ID","Username","Role"};
        DefaultTableModel model = new DefaultTableModel(columns,0);
        JTable table = new JTable(model);

        UserController uc = new UserController();
        List<User> users = uc.getAllUsers();

        for(User u : users){
            model.addRow(new Object[]{
                    u.getUserId(),
                    u.getUsername(),
                    u.getRole()
            });
        }

        JButton deleteBtn = new JButton("Delete User");

        deleteBtn.addActionListener(e -> {

            int row = table.getSelectedRow();

            if(row == -1){
                JOptionPane.showMessageDialog(this,"Select User!");
                return;
            }

            int userId = (int) model.getValueAt(row,0);
            uc.deleteUser(userId);

            model.removeRow(row);
            JOptionPane.showMessageDialog(this,"User Deleted!");
        });

        add(new JScrollPane(table),BorderLayout.CENTER);
        add(deleteBtn,BorderLayout.SOUTH);

        setVisible(true);
        
        JButton roleBtn = new JButton("Change Role");
        add(roleBtn,BorderLayout.NORTH);

        roleBtn.addActionListener(e -> {

            int row = table.getSelectedRow();

            if(row == -1){
                JOptionPane.showMessageDialog(this,"Select User!");
                return;
            }

            int userId = (int) model.getValueAt(row,0);

            String[] roles = {"Admin","Artist"};
            String newRole = (String) JOptionPane.showInputDialog(
                    this,
                    "Select New Role:",
                    "Change Role",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    roles,
                    roles[0]
            );

            if(newRole != null){
                uc.updateUserRole(userId,newRole);
                model.setValueAt(newRole,row,2);
                JOptionPane.showMessageDialog(this,"Role Updated!");
            }
        });
    }
    
}

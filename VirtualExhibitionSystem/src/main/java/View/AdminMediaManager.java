/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;

import Controller.MediaController;
import com.mycompany.virtualexhibitionsystem.Model.Media;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
public class AdminMediaManager extends JFrame {

    public AdminMediaManager(){

        setTitle("Manage Media");
        setSize(700,400);
        setLocationRelativeTo(null);

        String[] columns = {"ID","Title","Type","Likes"};
        DefaultTableModel model = new DefaultTableModel(columns,0);
        JTable table = new JTable(model);

        MediaController mc = new MediaController();
        List<Media> list = mc.getAllMediaFromDB();

        for(Media m : list){
            model.addRow(new Object[]{
                    m.getMediaId(),
                    m.getTitle(),
                    m.getMediaType(),
                    m.getLikes()
            });
        }

        JButton deleteBtn = new JButton("Delete Selected");

        deleteBtn.addActionListener(e -> {

            int row = table.getSelectedRow();

            if(row == -1){
                JOptionPane.showMessageDialog(this,"Select Media!");
                return;
            }

            int mediaId = (int) model.getValueAt(row,0);
            mc.deleteMedia(mediaId);

            model.removeRow(row);
            JOptionPane.showMessageDialog(this,"Deleted Successfully!");
        });

        add(new JScrollPane(table),BorderLayout.CENTER);
        add(deleteBtn,BorderLayout.SOUTH);

        setVisible(true);
    }
    
}

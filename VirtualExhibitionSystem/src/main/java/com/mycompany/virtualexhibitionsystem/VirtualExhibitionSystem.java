/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.virtualexhibitionsystem;

import View.LoginView;
import javax.swing.UIManager;

public class VirtualExhibitionSystem {

    public static void main(String[] args) {
        // تعيين مظهر التطبيق ليشبه نظام التشغيل
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // بدء التطبيق
        java.awt.EventQueue.invokeLater(() -> {
            new LoginView();
        });
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.virtualexhibitionsystem.Model;

public class DBConnection {
    public static LocalStorage getStorage() {
        return LocalStorage.getInstance();
    }
}
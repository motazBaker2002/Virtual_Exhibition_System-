/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import com.mycompany.virtualexhibitionsystem.Model.User;
import com.mycompany.virtualexhibitionsystem.Model.LocalStorage;
import java.util.List;

public class UserController {
    private LocalStorage storage;

    public UserController() {
        storage = LocalStorage.getInstance();
    }

    public User login(String username, String password, String role) {
        User user = storage.login(username, password);
        if (user != null && user.getRole().equals(role)) {
            return user;
        }
        return null;
    }

    public User login(String username, String password) {
        return storage.login(username, password);
    }

    public boolean register(String username, String password, String role) {
        return storage.register(username, password, role);
    }

    public List<User> getAllUsers() {
        return storage.getAllUsers();
    }

    public void deleteUser(int userId) {
        storage.deleteUser(userId);
    }

    public void updateUserRole(int userId, String newRole) {
        storage.updateUserRole(userId, newRole);
    }
}
package com.bank.managers;

import com.bank.model.User;
import com.bank.database.UserDB;

public class AuthManager {

    private UserDB repo = new UserDB();

    public void register(User user) {
        try {
            repo.register(user);
            System.out.println("Registration successful!");
        } catch (Exception e) {
            System.out.println("Registration failed: " + e.getMessage());
        }
    }
    
    
    public User login(String email, String password) {
        try {
            User user = repo.login(email, password);
            if (user == null) {
                System.out.println("Invalid email or password");
            }
            return user;
        } catch (Exception e) {
            System.out.println("Login error: " + e.getMessage());
            return null;
        }
    }
}
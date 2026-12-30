package com.assignment10.solid;

public class UserManager {

    public void registerUser(String name, String email) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Invalid name");
        }

        System.out.println("Saving user to database: " + name);
        System.out.println("Sending welcome email to: " + email);
    }
}

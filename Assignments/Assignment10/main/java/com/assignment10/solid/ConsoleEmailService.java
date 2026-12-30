package com.assignment10.solid;

public class ConsoleEmailService implements EmailService {

    @Override
    public void sendWelcomeEmail(String email) {
        System.out.println("Welcome email sent to: " + email);
    }
}

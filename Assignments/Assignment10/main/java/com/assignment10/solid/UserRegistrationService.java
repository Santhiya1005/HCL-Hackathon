package com.assignment10.solid;

public class UserRegistrationService {

    private final UserValidator validator;
    private final UserRepository repository;
    private final EmailService emailService;

    public UserRegistrationService(
            UserValidator validator,
            UserRepository repository,
            EmailService emailService) {

        this.validator = validator;
        this.repository = repository;
        this.emailService = emailService;
    }

    public void register(String name, String email) {

        if (!validator.isValid(name, email)) {
            System.out.println("Invalid user details");
            return;
        }

        repository.save(name, email);
        emailService.sendWelcomeEmail(email);
    }
}

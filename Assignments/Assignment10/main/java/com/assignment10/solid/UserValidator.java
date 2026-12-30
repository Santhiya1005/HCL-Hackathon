package com.assignment10.solid;

public class UserValidator {

    public boolean isValid(String name, String email) {
        return name != null && !name.isBlank()
                && email != null && email.contains("@");
    }
}

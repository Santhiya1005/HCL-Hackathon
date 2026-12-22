package com.example.books.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class IsbnValidator
        implements ConstraintValidator<ValidIsbn, String> {

    @Override
    public boolean isValid(String isbn,
                           ConstraintValidatorContext context) {

        if (isbn == null || isbn.isBlank()) {
            return true;
        }

        String value = isbn.replaceAll("[- ]", "");

        return isValidIsbn10(value) || isValidIsbn13(value);
    }

    private boolean isValidIsbn10(String isbn) {

        if (!isbn.matches("\\d{9}[\\dX]")) {
            return false;
        }

        int sum = 0;

        for (int i = 0; i < 10; i++) {
            int digit = (i == 9 && isbn.charAt(i) == 'X')
                    ? 10
                    : Character.getNumericValue(isbn.charAt(i));

            sum += digit * (10 - i);
        }

        return sum % 11 == 0;
    }

    private boolean isValidIsbn13(String isbn) {

        if (!isbn.matches("\\d{13}")) {
            return false;
        }

        int sum = 0;

        for (int i = 0; i < 12; i++) {
            int digit = Character.getNumericValue(isbn.charAt(i));
            sum += digit * (i % 2 == 0 ? 1 : 3);
        }

        int checkDigit = (10 - (sum % 10)) % 10;

        return checkDigit == Character.getNumericValue(isbn.charAt(12));
    }
}

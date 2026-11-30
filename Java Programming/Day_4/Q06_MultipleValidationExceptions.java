// Q6. Multiple Validation Exceptions - Tough
//
// Problem:
// Read a username and password. Throw custom exceptions in this order:
// UsernameTooShortException if username has fewer than 5 characters;
// PasswordTooShortException if password has fewer than 8 characters;
// WeakPasswordException if password contains no digit.
// Print Valid Credentials if all checks pass. Report only the first failure.
//
// Input: Username and password
// Expected Output: Valid Credentials or first validation error
//
// Test Cases:
// Input: satish Pass1234
// Output: Valid Credentials
//
// Input: ram abc
// Output: Username too short

import java.util.*;

public class Q06_MultipleValidationExceptions {
    static class UsernameTooShortException extends Exception {
        UsernameTooShortException(String message) {
            super(message);
        }
    }

    static class PasswordTooShortException extends Exception {
        PasswordTooShortException(String message) {
            super(message);
        }
    }

    static class WeakPasswordException extends Exception {
        WeakPasswordException(String message) {
            super(message);
        }
    }

    static void validateCredentials(String username, String password)
            throws UsernameTooShortException, PasswordTooShortException, WeakPasswordException {
        if (username.length() < 5) {
            throw new UsernameTooShortException("Username too short");
        }
        if (password.length() < 8) {
            throw new PasswordTooShortException("Password too short");
        }
        boolean hasDigit = false;
        for (int i = 0; i < password.length(); i++) {
            if (Character.isDigit(password.charAt(i))) {
                hasDigit = true;
                break;
            }
        }
        if (!hasDigit) {
            throw new WeakPasswordException("Weak password");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String username = sc.next();
        String password = sc.next();

        try {
            validateCredentials(username, password);
            System.out.println("Valid Credentials");
        } catch (UsernameTooShortException | PasswordTooShortException | WeakPasswordException e) {
            System.out.println(e.getMessage());
        }
    }
}


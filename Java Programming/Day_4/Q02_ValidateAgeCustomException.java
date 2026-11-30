// Q2. Validate Age with Custom Exception - Moderate
//
// Problem:
// Create an InvalidAgeException. Read age and throw this exception when age is below 18
// or above 100. Catch it and print Invalid age; otherwise print Eligible.
//
// Input: Age
// Expected Output: Eligible or Invalid age
//
// Test Cases:
// Input: 22
// Output: Eligible
//
// Input: 15
// Output: Invalid age

import java.util.*;

public class Q02_ValidateAgeCustomException {
    static class InvalidAgeException extends Exception {
        InvalidAgeException(String message) {
            super(message);
        }
    }

    static void validateAge(int age) throws InvalidAgeException {
        if (age < 18 || age > 100) {
            throw new InvalidAgeException("Invalid age");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        try {
            validateAge(age);
            System.out.println("Eligible");
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
    }
}


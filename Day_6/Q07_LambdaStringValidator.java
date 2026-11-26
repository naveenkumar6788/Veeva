// Q7. Lambda-Based String Validator - Moderate
//
// Problem:
// Define a functional interface StringTest with boolean test(String).
// Use a lambda to check whether a string contains at least one uppercase letter
// and at least one digit. Print Valid or Invalid.
//
// Input: One string
// Expected Output: Valid or Invalid
//
// Test Cases:
// Input: Java8
// Output: Valid
//
// Input: javaonly
// Output: Invalid

import java.util.*;

public class Q07_LambdaStringValidator {
    @FunctionalInterface
    interface StringTest {
        boolean test(String s);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.hasNextLine() ? sc.nextLine() : "";

        StringTest validator = s -> {
            boolean hasUpper = false;
            boolean hasDigit = false;
            for (int i = 0; i < s.length(); i++) {
                char ch = s.charAt(i);
                if (Character.isUpperCase(ch)) {
                    hasUpper = true;
                } else if (Character.isDigit(ch)) {
                    hasDigit = true;
                }
            }
            return hasUpper && hasDigit;
        };

        System.out.println(validator.test(input) ? "Valid" : "Invalid");
    }
}


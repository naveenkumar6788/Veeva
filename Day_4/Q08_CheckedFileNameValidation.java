// Q8. Checked Exception - File Name Validation - Easy
//
// Problem:
// Write a method validateFileName(String) that declares throws InvalidFileNameException.
// Reject blank names and names containing / or \.
// Read a file name, call the method, and print Valid File Name or Invalid File Name.
//
// Input: One line file name
// Expected Output: Validation result
//
// Test Cases:
// Input: report.txt
// Output: Valid File Name
//
// Input: docs/report.txt
// Output: Invalid File Name

import java.util.*;

public class Q08_CheckedFileNameValidation {
    static class InvalidFileNameException extends Exception {
        InvalidFileNameException(String message) {
            super(message);
        }
    }

    static void validateFileName(String fileName) throws InvalidFileNameException {
        if (fileName == null || fileName.trim().isEmpty()
                || fileName.contains("/") || fileName.contains("\\")) {
            throw new InvalidFileNameException("Invalid File Name");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String fileName = sc.hasNextLine() ? sc.nextLine() : "";

        try {
            validateFileName(fileName);
            System.out.println("Valid File Name");
        } catch (InvalidFileNameException e) {
            System.out.println(e.getMessage());
        }
    }
}


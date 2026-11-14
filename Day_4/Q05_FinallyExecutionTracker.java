// Q5. Finally Block Execution Tracker - Easy
//
// Problem:
// Read an integer. Attempt to parse it and print Parsed value if successful
// or Invalid number if parsing fails. In all cases, print Cleanup completed from finally.
//
// Input: One token
// Expected Output: Result message followed by Cleanup completed
//
// Test Cases:
// Input: 125
// Output:
// Parsed value: 125
// Cleanup completed
//
// Input: abc
// Output:
// Invalid number
// Cleanup completed

import java.util.*;

public class Q05_FinallyExecutionTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String token = sc.next();

        try {
            int value = Integer.parseInt(token);
            System.out.println("Parsed value: " + value);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number");
        } finally {
            System.out.println("Cleanup completed");
        }
    }
}


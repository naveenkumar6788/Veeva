// Q1. Safe Integer Division - Easy
//
// Problem:
// Read two integers and divide the first by the second inside try-catch.
// Handle division by zero and invalid numeric input.
// Print the quotient as an integer when valid.
//
// Input: Two integer tokens
// Expected Output: Quotient, Division by zero, or Invalid Input
//
// Test Cases:
// Input: 20 4
// Output: 5
//
// Input: 10 0
// Output: Division by zero

import java.util.*;

public class Q01_SafeIntegerDivision {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int quotient = a / b;
            System.out.println(quotient);
        } catch (ArithmeticException e) {
            System.out.println("Division by zero");
        } catch (InputMismatchException e) {
            System.out.println("Invalid Input");
        }
    }
}


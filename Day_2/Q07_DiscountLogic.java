// Q7. Debug the Discount Logic - Moderate
//
// Problem:
// A shop gives 10% discount when purchase amount is at least 5000
// and 5% when it is at least 2000; otherwise no discount.
// Implement a method that returns the final amount.
// Ensure boundary values are handled correctly. Read amount and print final amount to two decimals.
//
// Input: Purchase amount
// Expected Output: Final amount
//
// Test Cases:
// Input: 5000
// Output: 4500.00
//
// Input: 1999
// Output: 1999.00

import java.util.*;

public class Q07_DiscountLogic {
    static double calculateFinalAmount(double amount) {
        if (amount >= 5000) {
            return amount * 0.90;
        } else if (amount >= 2000) {
            return amount * 0.95;
        }
        return amount;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double amount = sc.nextDouble();
        System.out.printf("%.2f%n", calculateFinalAmount(amount));
    }
}


// Q9. Nested Exception Handling for Transfer - Tough
//
// Problem:
// Implement a transfer operation between two accounts.
// Validate positive amount, sufficient source balance and non-negative destination balance.
// Use custom exceptions InvalidAmountException and InsufficientFundsException.
// If any validation fails, no balance may change. Print both balances after the operation or the error.
//
// Input: Source balance, destination balance, transfer amount
// Expected Output: Updated balances or error
//
// Test Cases:
// Input: 1000 500 300
// Output:
// Source: 700.00
// Destination: 800.00
//
// Input: 100 500 200
// Output: Insufficient funds

import java.util.*;

public class Q09_NestedTransferExceptions {
    static class InvalidAmountException extends Exception {
        InvalidAmountException(String message) {
            super(message);
        }
    }

    static class InsufficientFundsException extends Exception {
        InsufficientFundsException(String message) {
            super(message);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double sourceBalance = sc.nextDouble();
        double destBalance = sc.nextDouble();
        double transferAmount = sc.nextDouble();

        try {
            try {
                if (transferAmount <= 0 || sourceBalance < 0 || destBalance < 0) {
                    throw new InvalidAmountException("Invalid amount");
                }
                if (transferAmount > sourceBalance) {
                    throw new InsufficientFundsException("Insufficient funds");
                }

                sourceBalance -= transferAmount;
                destBalance += transferAmount;

                System.out.printf("Source: %.2f%n", sourceBalance);
                System.out.printf("Destination: %.2f%n", destBalance);
            } catch (InvalidAmountException e) {
                System.out.println(e.getMessage());
            }
        } catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());
        }
    }
}


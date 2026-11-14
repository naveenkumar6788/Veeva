// Q4. Withdraw with InsufficientFundsException - Moderate
//
// Problem:
// Create a custom InsufficientFundsException. A bank account must reject a withdrawal
// greater than the current balance by throwing the exception.
// Read balance and withdrawal amount; print the remaining balance or the exception message.
//
// Input: Balance and withdrawal amount
// Expected Output: Remaining balance or Insufficient funds
//
// Test Cases:
// Input: 5000 1200
// Output: 3800.00
//
// Input: 1000 1500
// Output: Insufficient funds

import java.util.*;

public class Q04_WithdrawInsufficientFunds {
    static class InsufficientFundsException extends Exception {
        InsufficientFundsException(String message) {
            super(message);
        }
    }

    static class BankAccount {
        private double balance;

        BankAccount(double balance) {
            this.balance = balance;
        }

        double withdraw(double amount) throws InsufficientFundsException {
            if (amount > balance) {
                throw new InsufficientFundsException("Insufficient funds");
            }
            balance -= amount;
            return balance;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double balance = sc.nextDouble();
        double amount = sc.nextDouble();

        BankAccount account = new BankAccount(balance);
        try {
            double remaining = account.withdraw(amount);
            System.out.printf("%.2f%n", remaining);
        } catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());
        }
    }
}


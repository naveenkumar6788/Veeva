// Q3. Bank Account Class - Moderate
//
// Problem:
// Create a BankAccount class with private account number and balance.
// Implement deposit and withdraw methods.
// Reject non-positive deposits, withdrawals greater than balance, and non-positive withdrawals
// with the message Invalid Transaction.
// Process Q operations and print the balance after each accepted operation.
//
// Input: Initial balance; Q; operations D amount or W amount
// Expected Output: Balance after each accepted transaction; Invalid Transaction for rejected operation
//
// Test Cases:
// Input:
// 1000
// 3
// D 500
// W 200
// W 2000
// Output:
// 1500.00
// 1300.00
// Invalid Transaction
//
// Input:
// 0
// 2
// D 100
// W 0
// Output:
// 100.00
// Invalid Transaction

import java.util.*;

class BankAccount {
    private String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }
}

public class Q03_BankAccount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double initialBalance = sc.nextDouble();
        int q = sc.nextInt();

        BankAccount account = new BankAccount("ACC001", initialBalance);

        for (int i = 0; i < q; i++) {
            String op = sc.next();
            double amount = sc.nextDouble();

            boolean success;
            if ("D".equalsIgnoreCase(op)) {
                success = account.deposit(amount);
            } else if ("W".equalsIgnoreCase(op)) {
                success = account.withdraw(amount);
            } else {
                success = false;
            }

            if (success) {
                System.out.printf("%.2f%n", account.getBalance());
            } else {
                System.out.println("Invalid Transaction");
            }
        }
    }
}


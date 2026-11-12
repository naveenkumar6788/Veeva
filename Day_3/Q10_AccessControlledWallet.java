// Q10. Access-Controlled Wallet - Moderate
//
// Problem:
// Create a Wallet class with private balance and public deposit(), withdraw() and getBalance() methods.
// Deposits and withdrawals must be positive; withdrawal cannot exceed balance.
// Process operations and print the balance after each operation or the appropriate error message.
//
// Input: Initial balance; Q; D/W amount operations
// Expected Output: Updated balance or Invalid Amount/Insufficient Balance
//
// Test Cases:
// Input:
// 500
// 3
// D 200
// W 100
// W 1000
// Output:
// 700.00
// 600.00
// Insufficient Balance
//
// Input:
// 100
// 2
// D -5
// W 50
// Output:
// Invalid Amount
// 50.00

import java.util.*;

public class Q10_AccessControlledWallet {
    static class Wallet {
        private double balance;

        public Wallet(double balance) {
            this.balance = balance >= 0 ? balance : 0;
        }

        public double getBalance() {
            return balance;
        }

        public String deposit(double amount) {
            if (amount <= 0) {
                return "Invalid Amount";
            }
            balance += amount;
            return null;
        }

        public String withdraw(double amount) {
            if (amount <= 0) {
                return "Invalid Amount";
            }
            if (amount > balance) {
                return "Insufficient Balance";
            }
            balance -= amount;
            return null;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double initialBalance = sc.nextDouble();
        int q = sc.nextInt();

        Wallet wallet = new Wallet(initialBalance);

        for (int i = 0; i < q; i++) {
            String op = sc.next();
            double amount = sc.nextDouble();

            String error;
            if ("D".equalsIgnoreCase(op)) {
                error = wallet.deposit(amount);
            } else if ("W".equalsIgnoreCase(op)) {
                error = wallet.withdraw(amount);
            } else {
                error = "Invalid Amount";
            }

            if (error == null) {
                System.out.printf("%.2f%n", wallet.getBalance());
            } else {
                System.out.println(error);
            }
        }
    }
}


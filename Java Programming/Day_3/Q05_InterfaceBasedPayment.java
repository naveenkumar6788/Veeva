// Q5. Interface-Based Payment - Moderate
//
// Problem:
// Define a Payment interface with pay(amount). Implement CardPayment and UpiPayment.
// Card payment adds a processing fee of 2%; UPI has no fee.
// Read payment type and amount, then invoke pay through an interface reference.
// Print total charged to two decimals.
//
// Input: C or U and amount
// Expected Output: Total charged
//
// Test Cases:
// Input: C 1000
// Output: 1020.00
//
// Input: U 750
// Output: 750.00

import java.util.*;

public class Q05_InterfaceBasedPayment {
    interface Payment {
        double pay(double amount);
    }

    static class CardPayment implements Payment {
        @Override
        public double pay(double amount) {
            return amount * 1.02;
        }
    }

    static class UpiPayment implements Payment {
        @Override
        public double pay(double amount) {
            return amount;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String type = sc.next();
        double amount = sc.nextDouble();

        Payment payment;
        if ("C".equalsIgnoreCase(type)) {
            payment = new CardPayment();
        } else if ("U".equalsIgnoreCase(type)) {
            payment = new UpiPayment();
        } else {
            System.out.println("Invalid Payment Type");
            return;
        }

        System.out.printf("%.2f%n", payment.pay(amount));
    }
}


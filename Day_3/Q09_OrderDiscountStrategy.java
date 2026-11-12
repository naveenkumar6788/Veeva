// Q9. Order Processing with Strategy Interface - Tough
//
// Problem:
// Define a DiscountStrategy interface. Implement RegularDiscount (5%) and PremiumDiscount (15%).
// Read customer type and order amount, apply the selected strategy through the interface,
// and print payable amount. Reject negative amounts.
//
// Input: R or P; order amount
// Expected Output: Payable amount to two decimals, or Invalid Amount
//
// Test Cases:
// Input: P 2000
// Output: 1700.00
//
// Input: R -100
// Output: Invalid Amount

import java.util.*;

public class Q09_OrderDiscountStrategy {
    interface DiscountStrategy {
        double applyDiscount(double amount);
    }

    static class RegularDiscount implements DiscountStrategy {
        @Override
        public double applyDiscount(double amount) {
            return amount * 0.95;
        }
    }

    static class PremiumDiscount implements DiscountStrategy {
        @Override
        public double applyDiscount(double amount) {
            return amount * 0.85;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String customerType = sc.next();
        double orderAmount = sc.nextDouble();

        if (orderAmount < 0) {
            System.out.println("Invalid Amount");
            return;
        }

        DiscountStrategy strategy;
        if ("R".equalsIgnoreCase(customerType)) {
            strategy = new RegularDiscount();
        } else if ("P".equalsIgnoreCase(customerType)) {
            strategy = new PremiumDiscount();
        } else {
            System.out.println("Invalid Customer Type");
            return;
        }

        System.out.printf("%.2f%n", strategy.applyDiscount(orderAmount));
    }
}


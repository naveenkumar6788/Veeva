// Q8. Apply Discount with UnaryOperator - Easy
//
// Problem:
// Read N product prices and a discount percentage.
// Use a UnaryOperator<Double> lambda to apply the discount to each price.
// Print discounted prices to two decimal places.
//
// Input: N; N prices; discount percentage
// Expected Output: Discounted prices
//
// Test Cases:
// Input:
// 3
// 100 250 80
// 10
// Output: 90.00 225.00 72.00
//
// Input:
// 2
// 50 75
// 0
// Output: 50.00 75.00

import java.util.*;
import java.util.function.UnaryOperator;

public class Q08_ApplyDiscountUnaryOperator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        List<Double> prices = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            prices.add(sc.nextDouble());
        }
        double discountPercent = sc.nextDouble();

        UnaryOperator<Double> applyDiscount = price -> price * (1.0 - discountPercent / 100.0);

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < prices.size(); i++) {
            if (i > 0) {
                sb.append(" ");
            }
            sb.append(String.format(Locale.US, "%.2f", applyDiscount.apply(prices.get(i))));
        }
        System.out.println(sb.toString());
    }
}


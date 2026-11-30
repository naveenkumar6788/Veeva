// Q6. Group Transactions by Category - Tough
//
// Problem:
// Each transaction contains a category and an amount. Use streams and groupingBy
// to calculate total amount per category. Print categories alphabetically and totals
// to two decimals. Assume category names contain no spaces.
//
// Input: N followed by category and amount pairs
// Expected Output: Category and total lines
//
// Test Cases:
// Input:
// 4
// Food 100
// Travel 500
// Food 50
// Travel 200
// Output:
// Food 150.00
// Travel 700.00
//
// Input:
// 2
// Books 0
// Books 25
// Output:
// Books 25.00

import java.util.*;
import java.util.stream.Collectors;

public class Q06_GroupTransactionsByCategory {
    static class Transaction {
        String category;
        double amount;

        Transaction(String category, double amount) {
            this.category = category;
            this.amount = amount;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        List<Transaction> transactions = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String category = sc.next();
            double amount = sc.nextDouble();
            transactions.add(new Transaction(category, amount));
        }

        Map<String, Double> totals = transactions.stream()
                .collect(Collectors.groupingBy(
                        t -> t.category,
                        TreeMap::new,
                        Collectors.summingDouble(t -> t.amount)
                ));

        totals.forEach((cat, total) -> System.out.printf("%s %.2f%n", cat, total));
    }
}


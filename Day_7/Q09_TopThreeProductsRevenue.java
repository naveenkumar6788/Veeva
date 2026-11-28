// Q9. Top Three Products by Revenue - Tough
//
// Problem:
// Each product record contains product name, quantity sold and unit price.
// Use streams to calculate revenue and print the top three products by revenue descending;
// break ties by product name ascending. If fewer than three products exist, print all.
// Print revenue to two decimals.
//
// Input: N followed by name, quantity and unit price
// Expected Output: Ranked product and revenue lines
//
// Test Cases:
// Input:
// 4
// Pen 10 5
// Book 2 100
// Bag 1 300
// Pencil 20 2
// Output:
// Bag 300.00
// Book 200.00
// Pen 50.00
//
// Input:
// 2
// A 2 10
// B 1 20
// Output:
// A 20.00
// B 20.00

import java.util.*;

public class Q09_TopThreeProductsRevenue {
    static class Product {
        String name;
        int quantity;
        double unitPrice;

        Product(String name, int quantity, double unitPrice) {
            this.name = name;
            this.quantity = quantity;
            this.unitPrice = unitPrice;
        }

        double revenue() {
            return quantity * unitPrice;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        List<Product> products = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String name = sc.next();
            int qty = sc.nextInt();
            double price = sc.nextDouble();
            products.add(new Product(name, qty, price));
        }

        products.stream()
                .sorted(Comparator.comparingDouble(Product::revenue).reversed()
                        .thenComparing(p -> p.name))
                .limit(3)
                .forEach(p -> System.out.printf("%s %.2f%n", p.name, p.revenue()));
    }
}


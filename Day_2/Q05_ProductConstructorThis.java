// Q5. Constructor and this Keyword - Product - Easy
//
// Problem:
// Create a Product class with productId, name and price.
// Use a parameterized constructor and this to distinguish instance variables from parameters.
// Read values and display them. Do not allow a negative price; display Invalid Price.
//
// Input: Product ID, name, price
// Expected Output: Product details or Invalid Price
//
// Test Cases:
// Input: P101 Mouse 499.5
// Output: P101 Mouse 499.50
//
// Input: P102 Keyboard -20
// Output: Invalid Price

import java.util.*;

class Product {
    private String productId;
    private String name;
    private double price;

    public Product(String productId, String name, double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Invalid Price");
        }
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    public void display() {
        System.out.printf("%s %s %.2f%n", productId, name, price);
    }
}

public class Q05_ProductConstructorThis {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String productId = sc.next();
        String name = sc.next();
        double price = sc.nextDouble();

        try {
            Product product = new Product(productId, name, price);
            product.display();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}


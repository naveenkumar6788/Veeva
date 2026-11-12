// Q2. Shape Area Using Runtime Polymorphism - Moderate
//
// Problem:
// Create an abstract Shape class with an abstract area() method.
// Implement Circle and Rectangle. Read a shape type and its dimensions,
// store the object in a Shape reference, and print its area to two decimals. Use pi = 3.14.
//
// Input: C radius, or R length width
// Expected Output: Area
//
// Test Cases:
// Input: C 3
// Output: 28.26
//
// Input: R 4 5
// Output: 20.00

import java.util.*;

public class Q02_ShapeAreaPolymorphism {
    static abstract class Shape {
        abstract double area();
    }

    static class Circle extends Shape {
        private double radius;

        Circle(double radius) {
            this.radius = radius;
        }

        @Override
        double area() {
            return 3.14 * radius * radius;
        }
    }

    static class Rectangle extends Shape {
        private double length;
        private double width;

        Rectangle(double length, double width) {
            this.length = length;
            this.width = width;
        }

        @Override
        double area() {
            return length * width;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String type = sc.next();
        Shape shape;

        if ("C".equalsIgnoreCase(type)) {
            double radius = sc.nextDouble();
            shape = new Circle(radius);
        } else if ("R".equalsIgnoreCase(type)) {
            double length = sc.nextDouble();
            double width = sc.nextDouble();
            shape = new Rectangle(length, width);
        } else {
            System.out.println("Invalid Shape");
            return;
        }

        System.out.printf("%.2f%n", shape.area());
    }
}


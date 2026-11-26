// Q4. Custom Functional Interface - Power - Moderate
//
// Problem:
// Create a functional interface Calculator with a method compute(int a, int b).
// Implement it using a lambda to calculate a raised to the power b for non-negative b.
// Read a and b and print the result. Assume the result fits in a 64-bit integer.
//
// Input: Two integers a and b
// Expected Output: a raised to b
//
// Test Cases:
// Input: 2 5
// Output: 32
//
// Input: 7 0
// Output: 1

import java.util.*;

public class Q04_CustomFunctionalInterfacePower {
    @FunctionalInterface
    interface Calculator {
        long compute(int a, int b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        Calculator power = (base, exp) -> {
            long result = 1;
            for (int i = 0; i < exp; i++) {
                result *= base;
            }
            return result;
        };

        System.out.println(power.compute(a, b));
    }
}


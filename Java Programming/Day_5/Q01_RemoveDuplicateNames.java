// Q1. Remove Duplicate Names - Easy
//
// Problem:
// Read N names and store them in a LinkedHashSet.
// Print unique names in the order of their first occurrence. Matching is case-sensitive.
//
// Input: N followed by N names
// Expected Output: Unique names separated by spaces
//
// Test Cases:
// Input:
// 6
// Ravi Anu Ravi Sam anu Anu
// Output: Ravi Anu Sam anu
//
// Input:
// 4
// A A A A
// Output: A

import java.util.*;

public class Q01_RemoveDuplicateNames {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        Set<String> uniqueNames = new LinkedHashSet<>();
        for (int i = 0; i < n; i++) {
            uniqueNames.add(sc.next());
        }

        System.out.println(String.join(" ", uniqueNames));
    }
}


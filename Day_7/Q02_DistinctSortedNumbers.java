// Q2. Distinct Sorted Numbers - Easy
//
// Problem:
// Read N integers. Use a stream to remove duplicates and print the distinct values in ascending order.
//
// Input: N followed by N integers
// Expected Output: Distinct sorted values or None
//
// Test Cases:
// Input:
// 7
// 4 2 4 1 2 5 1
// Output: 1 2 4 5
//
// Input:
// 4
// 8 8 8 8
// Output: 8

import java.util.*;
import java.util.stream.Collectors;

public class Q02_DistinctSortedNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        List<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            numbers.add(sc.nextInt());
        }

        String result = numbers.stream()
                .distinct()
                .sorted()
                .map(String::valueOf)
                .collect(Collectors.joining(" "));

        System.out.println(result.isEmpty() ? "None" : result);
    }
}


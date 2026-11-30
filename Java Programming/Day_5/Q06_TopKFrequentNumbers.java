// Q6. Top K Frequent Numbers - Tough
//
// Problem:
// Given N integers and K, print the K most frequent distinct numbers.
// Sort by frequency descending; break ties by number ascending.
// If K exceeds the number of distinct values, print all distinct values in that order.
//
// Input: N; array; K
// Expected Output: Numbers separated by spaces
//
// Test Cases:
// Input:
// 8
// 4 4 6 6 6 2 2 9
// 2
// Output: 6 2
//
// Input:
// 5
// 3 1 3 1 2
// 5
// Output: 1 3 2

import java.util.*;

public class Q06_TopKFrequentNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        Map<Integer, Integer> freq = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int val = sc.nextInt();
            freq.put(val, freq.getOrDefault(val, 0) + 1);
        }
        int k = sc.nextInt();

        List<Integer> distinct = new ArrayList<>(freq.keySet());
        distinct.sort((a, b) -> {
            int cmp = Integer.compare(freq.get(b), freq.get(a));
            if (cmp != 0) {
                return cmp;
            }
            return Integer.compare(a, b);
        });

        int limit = Math.min(k, distinct.size());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < limit; i++) {
            if (i > 0) {
                sb.append(" ");
            }
            sb.append(distinct.get(i));
        }
        System.out.println(sb.toString());
    }
}


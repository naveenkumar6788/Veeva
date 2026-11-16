// Q8. Merge Two Sorted Lists - Easy
//
// Problem:
// Read two already sorted integer lists and merge them into one sorted list.
// Preserve duplicates. Do not use a sorting method on the combined list.
//
// Input: N; first list; M; second list
// Expected Output: Merged sorted sequence
//
// Test Cases:
// Input:
// 4
// 1 3 5 7
// 3
// 2 3 8
// Output: 1 2 3 3 5 7 8
//
// Input:
// 0
// 3 -2 0 4
// Output: -2 0 4

import java.util.*;

public class Q08_MergeTwoSortedLists {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Integer> list1 = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            list1.add(sc.nextInt());
        }

        int m = sc.nextInt();
        List<Integer> list2 = new ArrayList<>(m);
        for (int i = 0; i < m; i++) {
            list2.add(sc.nextInt());
        }

        List<Integer> merged = new ArrayList<>(n + m);
        int i = 0;
        int j = 0;
        while (i < n && j < m) {
            if (list1.get(i) <= list2.get(j)) {
                merged.add(list1.get(i++));
            } else {
                merged.add(list2.get(j++));
            }
        }
        while (i < n) {
            merged.add(list1.get(i++));
        }
        while (j < m) {
            merged.add(list2.get(j++));
        }

        StringBuilder sb = new StringBuilder();
        for (int k = 0; k < merged.size(); k++) {
            if (k > 0) {
                sb.append(" ");
            }
            sb.append(merged.get(k));
        }
        System.out.println(sb.toString());
    }
}


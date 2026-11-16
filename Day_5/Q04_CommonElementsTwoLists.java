// Q4. Common Elements in Two Lists - Easy
//
// Problem:
// Read two integer lists and print their common distinct elements in ascending order.
// If there are no common elements, print None.
//
// Input: N and first list; M and second list
// Expected Output: Common values or None
//
// Test Cases:
// Input:
// 5
// 1 2 3 4 5
// 4
// 3 5 7 9
// Output: 3 5
//
// Input:
// 2
// 1 2
// 2
// 3 4
// Output: None

import java.util.*;

public class Q04_CommonElementsTwoLists {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Set<Integer> firstSet = new HashSet<>();
        for (int i = 0; i < n; i++) {
            firstSet.add(sc.nextInt());
        }

        int m = sc.nextInt();
        Set<Integer> common = new TreeSet<>();
        for (int i = 0; i < m; i++) {
            int val = sc.nextInt();
            if (firstSet.contains(val)) {
                common.add(val);
            }
        }

        if (common.isEmpty()) {
            System.out.println("None");
        } else {
            StringBuilder sb = new StringBuilder();
            for (int val : common) {
                if (sb.length() > 0) {
                    sb.append(" ");
                }
                sb.append(val);
            }
            System.out.println(sb.toString());
        }
    }
}


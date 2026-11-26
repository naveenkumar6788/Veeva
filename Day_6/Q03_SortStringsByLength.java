// Q3. Sort Strings by Length - Moderate
//
// Problem:
// Read N words and sort them using a lambda comparator by increasing length.
// If lengths are equal, sort alphabetically. Print the resulting list.
//
// Input: N followed by N words
// Expected Output: Sorted words separated by spaces
//
// Test Cases:
// Input:
// 5
// pear fig banana kiwi plum
// Output: fig kiwi pear plum banana
//
// Input:
// 4
// at be to an
// Output: an at be to

import java.util.*;

public class Q03_SortStringsByLength {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        List<String> words = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            words.add(sc.next());
        }

        words.sort((a, b) -> {
            if (a.length() != b.length()) {
                return Integer.compare(a.length(), b.length());
            }
            return a.compareTo(b);
        });

        System.out.println(String.join(" ", words));
    }
}


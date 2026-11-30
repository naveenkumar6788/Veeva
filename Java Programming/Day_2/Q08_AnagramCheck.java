// Q8. Anagram Check - Moderate
//
// Problem:
// Read two strings and determine whether they are anagrams.
// Ignore spaces and letter case. Consider all remaining characters, including digits.
// Print Yes or No.
//
// Input: Two lines of text
// Expected Output: Yes or No
//
// Test Cases:
// Input:
// Dormitory
// Dirty room
// Output: Yes
//
// Input:
// hello
// world
// Output: No

import java.util.*;

public class Q08_AnagramCheck {
    private static String normalize(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch != ' ') {
                sb.append(Character.toLowerCase(ch));
            }
        }
        char[] arr = sb.toString().toCharArray();
        Arrays.sort(arr);
        return new String(arr);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String first = sc.hasNextLine() ? sc.nextLine() : "";
        String second = sc.hasNextLine() ? sc.nextLine() : "";

        if (normalize(first).equals(normalize(second))) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }
}


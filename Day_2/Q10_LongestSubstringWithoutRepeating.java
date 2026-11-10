// Q10. Longest Substring Without Repeating Characters - Tough
//
// Problem:
// Given a string, find the length of the longest contiguous substring containing no repeated characters.
// Treat uppercase and lowercase as different. Target O(N) time.
//
// Input: One string
// Expected Output: Length of longest valid substring
//
// Test Cases:
// Input: abcabcbb
// Output: 3
//
// Input: pwwkew
// Output: 3

import java.util.*;

public class Q10_LongestSubstringWithoutRepeating {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.hasNextLine() ? sc.nextLine() : "";

        Map<Character, Integer> lastIndex = new HashMap<>();
        int maxLen = 0;
        int left = 0;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            if (lastIndex.containsKey(ch)) {
                left = Math.max(left, lastIndex.get(ch) + 1);
            }
            lastIndex.put(ch, right);
            maxLen = Math.max(maxLen, right - left + 1);
        }

        System.out.println(maxLen);
    }
}


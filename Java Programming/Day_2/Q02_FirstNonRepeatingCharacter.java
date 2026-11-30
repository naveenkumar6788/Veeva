// Q2. First Non-Repeating Character - Moderate
//
// Problem:
// Given a string, print the first character that occurs exactly once, preserving case.
// If every character repeats, print None. Ignore spaces when counting, but return the original character.
//
// Input: One line of text
// Expected Output: First non-repeating character, or None
//
// Test Cases:
// Input: swiss
// Output: w
//
// Input: aabbcc
// Output: None

import java.util.*;

public class Q02_FirstNonRepeatingCharacter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.hasNextLine() ? sc.nextLine() : "";

        Map<Character, Integer> freq = new HashMap<>();
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            if (ch == ' ') {
                continue;
            }
            freq.put(ch, freq.getOrDefault(ch, 0) + 1);
        }

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            if (ch != ' ' && freq.get(ch) == 1) {
                System.out.println(ch);
                return;
            }
        }

        System.out.println("None");
    }
}


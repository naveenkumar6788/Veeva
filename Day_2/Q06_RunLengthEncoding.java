// Q6. Run-Length Encoding - Tough
//
// Problem:
// Compress a string by replacing each consecutive run with the character followed by its count,
// including count only when the character repeats. For example, aaabbc becomes a3b2c.
// If the compressed string is not shorter, print the original string.
//
// Input: One string containing letters only
// Expected Output: Compressed or original string, whichever is shorter
//
// Test Cases:
// Input: aaabbc
// Output: a3b2c
//
// Input: abc
// Output: abc

import java.util.*;

public class Q06_RunLengthEncoding {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.hasNextLine() ? sc.nextLine() : "";
        if (s.isEmpty()) {
            System.out.println("");
            return;
        }

        StringBuilder compressed = new StringBuilder();
        int count = 1;

        for (int i = 1; i <= s.length(); i++) {
            if (i < s.length() && s.charAt(i) == s.charAt(i - 1)) {
                count++;
            } else {
                compressed.append(s.charAt(i - 1));
                if (count > 1) {
                    compressed.append(count);
                }
                count = 1;
            }
        }

        if (compressed.length() < s.length()) {
            System.out.println(compressed.toString());
        } else {
            System.out.println(s);
        }
    }
}


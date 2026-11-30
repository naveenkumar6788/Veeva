// Q9. Immutable String Builder - Easy
//
// Problem:
// Read a sentence and a word. Replace every occurrence of the word with its uppercase form
// using StringBuilder or appropriate String methods. Matching is case-sensitive.
//
// Input: Sentence; target word
// Expected Output: Modified sentence
//
// Test Cases:
// Input:
// java is fun and java is popular
// java
// Output:
// JAVA is fun and JAVA is popular
//
// Input:
// I like Python
// java
// Output:
// I like Python

import java.util.*;

public class Q09_ImmutableStringBuilder {
    private static boolean isWordChar(char ch) {
        return Character.isLetterOrDigit(ch) || ch == '_';
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String sentence = sc.hasNextLine() ? sc.nextLine() : "";
        String word = sc.hasNextLine() ? sc.nextLine().trim() : "";

        if (word.isEmpty()) {
            System.out.println(sentence);
            return;
        }

        String upper = word.toUpperCase();
        StringBuilder result = new StringBuilder();
        int i = 0;
        int n = sentence.length();
        int m = word.length();

        while (i < n) {
            if (i + m <= n && sentence.startsWith(word, i)) {
                boolean leftOk = (i == 0) || !isWordChar(sentence.charAt(i - 1));
                boolean rightOk = (i + m == n) || !isWordChar(sentence.charAt(i + m));
                if (leftOk && rightOk) {
                    result.append(upper);
                    i += m;
                    continue;
                }
            }
            result.append(sentence.charAt(i));
            i++;
        }

        System.out.println(result.toString());
    }
}


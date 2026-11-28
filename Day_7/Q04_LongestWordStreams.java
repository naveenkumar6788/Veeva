// Q4. Longest Word Using Streams - Moderate
//
// Problem:
// Read a sentence and use streams to find the longest word.
// Ignore punctuation at the beginning and end of each word.
// If multiple words have the same maximum length, print the alphabetically first word.
//
// Input: One line sentence
// Expected Output: Longest word
//
// Test Cases:
// Input: Java streams simplify data processing!
// Output: processing
//
// Input: cat dog ant
// Output: ant

import java.util.*;

public class Q04_LongestWordStreams {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.hasNextLine() ? sc.nextLine() : "";

        String longest = Arrays.stream(line.trim().split("\\s+"))
                .map(w -> w.replaceAll("^\\p{Punct}+|\\p{Punct}+$", ""))
                .filter(w -> !w.isEmpty())
                .min(Comparator.comparingInt(String::length).reversed()
                        .thenComparing(Comparator.naturalOrder()))
                .orElse("");

        System.out.println(longest);
    }
}


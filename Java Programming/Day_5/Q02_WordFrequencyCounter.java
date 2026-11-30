// Q2. Word Frequency Counter - Moderate
//
// Problem:
// Read a line of text, convert words to lowercase, remove punctuation at word boundaries,
// and count each word using a HashMap. Print each distinct word and its frequency in alphabetical order.
//
// Input: One line of text
// Expected Output: word=count lines in alphabetical order
//
// Test Cases:
// Input: Java is fun, Java is powerful.
// Output:
// fun=1
// is=2
// java=2
// powerful=1
//
// Input: Hi hi HI!
// Output:
// hi=3

import java.util.*;

public class Q02_WordFrequencyCounter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.hasNextLine() ? sc.nextLine() : "";

        Map<String, Integer> freq = new HashMap<>();
        String[] tokens = line.trim().split("\\s+");
        for (String token : tokens) {
            String cleaned = token.toLowerCase().replaceAll("^[^a-z0-9]+|[^a-z0-9]+$", "");
            if (!cleaned.isEmpty()) {
                freq.put(cleaned, freq.getOrDefault(cleaned, 0) + 1);
            }
        }

        List<String> words = new ArrayList<>(freq.keySet());
        Collections.sort(words);
        for (String word : words) {
            System.out.println(word + "=" + freq.get(word));
        }
    }
}


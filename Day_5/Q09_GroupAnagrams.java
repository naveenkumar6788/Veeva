// Q9. Group Anagrams - Tough
//
// Problem:
// Given N words, group words that are anagrams of one another.
// Print each group on a separate line; sort words within each group alphabetically
// and order groups by their first word alphabetically.
// Treat letters as lowercase for grouping but preserve original spelling in output.
//
// Input: N followed by N words
// Expected Output: Deterministically ordered anagram groups
//
// Test Cases:
// Input:
// 6
// cat act dog tac god tea
// Output:
// act cat tac
// dog god
// tea
//
// Input:
// 3
// Listen silent enlist
// Output:
// Listen enlist silent

import java.util.*;

public class Q09_GroupAnagrams {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        Map<String, List<String>> groupsMap = new HashMap<>();
        for (int i = 0; i < n; i++) {
            String word = sc.next();
            char[] chars = word.toLowerCase().toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);

            groupsMap.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
        }

        List<List<String>> groups = new ArrayList<>(groupsMap.values());
        for (List<String> group : groups) {
            Collections.sort(group);
        }
        groups.sort(Comparator.comparing(group -> group.get(0)));

        for (List<String> group : groups) {
            System.out.println(String.join(" ", group));
        }
    }
}


// Q8. Convert Names to Initials - Easy
//
// Problem:
// Read N full names (one per line). Use streams to convert each name into initials
// followed by a period, with each initial uppercase. Ignore extra spaces.
// Example: Ravi Kumar becomes R.K.
//
// Input: N followed by N full-name lines
// Expected Output: Initials, one per line
//
// Test Cases:
// Input:
// 2
// Ravi Kumar
// Anu Devi Rao
// Output:
// R.K.
// A.D.R.
//
// Input:
// 1
// sai
// Output:
// S.

import java.util.*;
import java.util.stream.Collectors;

public class Q08_ConvertNamesToInitials {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());

        List<String> lines = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            lines.add(sc.hasNextLine() ? sc.nextLine() : "");
        }

        lines.stream()
                .map(line -> Arrays.stream(line.trim().split("\\s+"))
                        .filter(part -> !part.isEmpty())
                        .map(part -> Character.toUpperCase(part.charAt(0)) + ".")
                        .collect(Collectors.joining()))
                .forEach(System.out::println);
    }
}


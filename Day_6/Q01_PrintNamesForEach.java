// Q1. Print Names Using forEach - Easy
//
// Problem:
// Read N names into a List and use forEach with a lambda expression
// to print each name on a separate line, prefixed with its 1-based position.
//
// Input: N followed by N names
// Expected Output: Numbered names
//
// Test Cases:
// Input:
// 3
// Ravi Anu Sam
// Output:
// 1. Ravi
// 2. Anu
// 3. Sam
//
// Input:
// 1
// Maya
// Output:
// 1. Maya

import java.util.*;

public class Q01_PrintNamesForEach {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        List<String> names = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            names.add(sc.next());
        }

        int[] pos = {1};
        names.forEach(name -> System.out.println((pos[0]++) + ". " + name));
    }
}


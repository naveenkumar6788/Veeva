// Q5. Student Marks Map - Easy
//
// Problem:
// Store student roll numbers and marks in a TreeMap. Read N records, then a roll number to search.
// Print the corresponding marks or Not Found. The output order of map entries is not required.
//
// Input: N; roll-number/marks pairs; search roll number
// Expected Output: Marks or Not Found
//
// Test Cases:
// Input:
// 3
// 103 80
// 101 90
// 102 75
// 102
// Output: 75
//
// Input:
// 2
// 1 88
// 2 91
// 5
// Output: Not Found

import java.util.*;

public class Q05_StudentMarksMap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        Map<Integer, String> marksMap = new TreeMap<>();
        for (int i = 0; i < n; i++) {
            int roll = sc.nextInt();
            String marks = sc.next();
            marksMap.put(roll, marks);
        }

        int searchRoll = sc.nextInt();
        System.out.println(marksMap.getOrDefault(searchRoll, "Not Found"));
    }
}


// Q1. Count Passing Marks - Easy
//
// Problem:
// Read N marks and a passing threshold. Create a stream and count how many marks
// are greater than or equal to the threshold. Print the count.
//
// Input: N; marks; threshold
// Expected Output: Count
//
// Test Cases:
// Input:
// 5
// 35 60 75 20 90
// 40
// Output: 3
//
// Input:
// 3
// 10 20 30
// 35
// Output: 0

import java.util.*;

public class Q01_CountPassingMarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        List<Integer> marks = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            marks.add(sc.nextInt());
        }
        int threshold = sc.nextInt();

        long count = marks.stream()
                .filter(m -> m >= threshold)
                .count();

        System.out.println(count);
    }
}


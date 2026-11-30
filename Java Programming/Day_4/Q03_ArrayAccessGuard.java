// Q3. Array Access Guard - Easy
//
// Problem:
// Read N, an array of N integers and an index. Print the element at that index.
// Handle an invalid index using ArrayIndexOutOfBoundsException and print Index out of range.
//
// Input: N; array; index
// Expected Output: Element or Index out of range
//
// Test Cases:
// Input:
// 4
// 10 20 30 40
// 2
// Output: 30
//
// Input:
// 3
// 5 6 7
// 5
// Output: Index out of range

import java.util.*;

public class Q03_ArrayAccessGuard {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int index = sc.nextInt();

        try {
            System.out.println(arr[index]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Index out of range");
        }
    }
}


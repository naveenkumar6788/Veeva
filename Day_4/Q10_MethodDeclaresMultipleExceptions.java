// Q10. Method Declares Multiple Exceptions - Moderate
//
// Problem:
// Create a method that accepts an array and an index and returns the integer value at that index.
// Declare the relevant exception using throws and handle invalid index in the caller.
// Also handle an empty array.
//
// Input: N; N integers; index
// Expected Output: Selected value or Invalid index/Empty array
//
// Test Cases:
// Input:
// 3
// 4 8 12
// 1
// Output: 8
//
// Input:
// 0
// 0
// Output: Empty array

import java.util.*;

public class Q10_MethodDeclaresMultipleExceptions {
    static int getElement(int[] arr, int index)
            throws IllegalArgumentException, ArrayIndexOutOfBoundsException {
        if (arr.length == 0) {
            throw new IllegalArgumentException("Empty array");
        }
        return arr[index];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[Math.max(n, 0)];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int index = sc.nextInt();

        try {
            System.out.println(getElement(arr, index));
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid index");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}


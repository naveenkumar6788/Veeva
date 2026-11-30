// Q5. Sum of Squares of Odd Numbers - Easy
//
// Problem:
// Read N integers. Using a stream, filter odd numbers, square them,
// and calculate their sum. Print 0 if there are no odd numbers.
//
// Input: N followed by N integers
// Expected Output: Sum of squares
//
// Test Cases:
// Input:
// 5
// 1 2 3 4 5
// Output: 35
//
// Input:
// 3
// 2 4 6
// Output: 0

import java.util.*;

public class Q05_SumOfSquaresOddNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        List<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            numbers.add(sc.nextInt());
        }

        long sumOfSquares = numbers.stream()
                .filter(x -> x % 2 != 0)
                .mapToLong(x -> (long) x * x)
                .sum();

        System.out.println(sumOfSquares);
    }
}


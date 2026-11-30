// Q2. Remove Even Numbers Using removeIf - Easy
//
// Problem:
// Read N integers into an ArrayList. Use removeIf with a lambda expression
// to remove all even values. Print the remaining values in their original order,
// or None if the list becomes empty.
//
// Input: N followed by N integers
// Expected Output: Remaining odd values or None
//
// Test Cases:
// Input:
// 6
// 1 2 3 4 5 6
// Output: 1 3 5
//
// Input:
// 3
// 2 4 6
// Output: None

import java.util.*;

public class Q02_RemoveEvenRemoveIf {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        List<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            numbers.add(sc.nextInt());
        }

        numbers.removeIf(num -> num % 2 == 0);

        if (numbers.isEmpty()) {
            System.out.println("None");
        } else {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < numbers.size(); i++) {
                if (i > 0) {
                    sb.append(" ");
                }
                sb.append(numbers.get(i));
            }
            System.out.println(sb.toString());
        }
    }
}


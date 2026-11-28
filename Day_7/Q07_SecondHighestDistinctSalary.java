// Q7. Find Second Highest Distinct Salary - Moderate
//
// Problem:
// Read N salaries and use streams to find the second-highest distinct salary.
// Print None if fewer than two distinct salaries exist.
//
// Input: N followed by salaries
// Expected Output: Second-highest distinct salary or None
//
// Test Cases:
// Input:
// 6
// 30000 50000 40000 50000 20000 40000
// Output: 40000
//
// Input:
// 3
// 10000 10000 10000
// Output: None

import java.util.*;

public class Q07_SecondHighestDistinctSalary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        List<Double> salaries = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            salaries.add(sc.nextDouble());
        }

        Optional<Double> secondHighest = salaries.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst();

        if (secondHighest.isPresent()) {
            double val = secondHighest.get();
            if (val == Math.rint(val)) {
                System.out.println((long) val);
            } else {
                System.out.println(val);
            }
        } else {
            System.out.println("None");
        }
    }
}


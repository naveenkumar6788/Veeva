// Q3. Employee Salary Transformation - Moderate
//
// Problem:
// Read N employee salaries. Use map() to increase every salary by 10%,
// filter() to retain updated salaries of at least the specified minimum,
// sort() ascending, and collect the results. Print to two decimals.
//
// Input: N; salaries; minimum updated salary
// Expected Output: Filtered updated salaries
//
// Test Cases:
// Input:
// 4
// 20000 30000 40000 50000
// 33000
// Output: 33000.00 44000.00 55000.00
//
// Input:
// 2
// 10000 15000
// 50000
// Output: None

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

public class Q03_EmployeeSalaryTransformation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        List<Double> salaries = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            salaries.add(sc.nextDouble());
        }
        double minUpdated = sc.nextDouble();

        List<Double> updated = salaries.stream()
                .map(s -> BigDecimal.valueOf(s).multiply(BigDecimal.valueOf(1.10)).doubleValue())
                .filter(s -> s >= minUpdated)
                .sorted()
                .collect(Collectors.toList());

        if (updated.isEmpty()) {
            System.out.println("None");
        } else {
            String output = updated.stream()
                    .map(s -> String.format(Locale.US, "%.2f", s))
                    .collect(Collectors.joining(" "));
            System.out.println(output);
        }
    }
}


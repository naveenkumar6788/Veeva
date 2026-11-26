// Q5. Filter Employees with Lambda - Easy
//
// Problem:
// Create an Employee class with name and salary.
// Read N employees and use a lambda-based removeIf or filtering approach
// to retain employees whose salary is at least the given threshold.
// Print names in input order.
//
// Input: N; employee records; threshold
// Expected Output: Qualifying employee names or None
//
// Test Cases:
// Input:
// 3
// Ravi 30000
// Anu 45000
// Sam 25000
// 30000
// Output: Ravi Anu
//
// Input:
// 2
// A 10000
// B 15000
// 20000
// Output: None

import java.util.*;

public class Q05_FilterEmployeesLambda {
    static class Employee {
        String name;
        double salary;

        Employee(String name, double salary) {
            this.name = name;
            this.salary = salary;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        List<Employee> employees = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String name = sc.next();
            double salary = sc.nextDouble();
            employees.add(new Employee(name, salary));
        }

        double threshold = sc.nextDouble();
        employees.removeIf(emp -> emp.salary < threshold);

        if (employees.isEmpty()) {
            System.out.println("None");
        } else {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < employees.size(); i++) {
                if (i > 0) {
                    sb.append(" ");
                }
                sb.append(employees.get(i).name);
            }
            System.out.println(sb.toString());
        }
    }
}


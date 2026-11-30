// Q3. Sort Employees by Salary - Moderate
//
// Problem:
// Create an Employee class with id, name and salary. Read N employees and sort them
// by salary ascending; if salaries tie, sort by name alphabetically. Print id, name and salary.
//
// Input: N followed by employee records
// Expected Output: Sorted employee records
//
// Test Cases:
// Input:
// 3
// 1 Ravi 50000
// 2 Anu 40000
// 3 Balu 40000
// Output:
// 2 Anu 40000.00
// 3 Balu 40000.00
// 1 Ravi 50000.00
//
// Input:
// 2
// 4 Zed 20000
// 5 Amy 20000
// Output:
// 5 Amy 20000.00
// 4 Zed 20000.00

import java.util.*;

public class Q03_SortEmployeesBySalary {
    static class Employee {
        int id;
        String name;
        double salary;

        Employee(int id, String name, double salary) {
            this.id = id;
            this.name = name;
            this.salary = salary;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        List<Employee> employees = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int id = sc.nextInt();
            String name = sc.next();
            double salary = sc.nextDouble();
            employees.add(new Employee(id, name, salary));
        }

        employees.sort(Comparator.comparingDouble((Employee e) -> e.salary).thenComparing(e -> e.name));

        for (Employee e : employees) {
            System.out.printf("%d %s %.2f%n", e.id, e.name, e.salary);
        }
    }
}


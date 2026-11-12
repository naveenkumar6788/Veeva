// Q4. Employee Bonus Hierarchy - Moderate
//
// Problem:
// Create a base Employee class and Manager and Developer subclasses.
// Override calculateBonus(): Manager receives 20% of salary; Developer receives 15%.
// Read employee type, name and salary; use a base-class reference to call the overridden method.
//
// Input: Type M or D, name, salary
// Expected Output: Name and bonus to two decimals
//
// Test Cases:
// Input: M Ravi 50000
// Output:
// Ravi
// 10000.00
//
// Input: D Anu 40000
// Output:
// Anu
// 6000.00

import java.util.*;

public class Q04_EmployeeBonusHierarchy {
    static class Employee {
        protected String name;
        protected double salary;

        Employee(String name, double salary) {
            this.name = name;
            this.salary = salary;
        }

        double calculateBonus() {
            return 0.0;
        }
    }

    static class Manager extends Employee {
        Manager(String name, double salary) {
            super(name, salary);
        }

        @Override
        double calculateBonus() {
            return salary * 0.20;
        }
    }

    static class Developer extends Employee {
        Developer(String name, double salary) {
            super(name, salary);
        }

        @Override
        double calculateBonus() {
            return salary * 0.15;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String type = sc.next();
        String name = sc.next();
        double salary = sc.nextDouble();

        Employee emp;
        if ("M".equalsIgnoreCase(type)) {
            emp = new Manager(name, salary);
        } else if ("D".equalsIgnoreCase(type)) {
            emp = new Developer(name, salary);
        } else {
            emp = new Employee(name, salary);
        }

        System.out.println(emp.name);
        System.out.printf("%.2f%n", emp.calculateBonus());
    }
}


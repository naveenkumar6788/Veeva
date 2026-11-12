// Q1. Encapsulated Employee Salary - Easy
//
// Problem:
// Create an Employee class with private employeeId, name and salary.
// Provide getters and a setter that accepts only non-negative salary.
// Read the details, update salary, and print the final salary.
// If update is invalid, retain the old salary.
//
// Input: ID, name, initial salary, new salary
// Expected Output: Final salary or Invalid Salary followed by unchanged salary
//
// Test Cases:
// Input: 10 Meena 30000 35000
// Output: 35000.00
//
// Input: 11 Arun 28000 -500
// Output:
// Invalid Salary
// 28000.00

import java.util.*;

public class Q01_EncapsulatedEmployeeSalary {
    static class Employee {
        private int employeeId;
        private String name;
        private double salary;

        public Employee(int employeeId, String name, double salary) {
            this.employeeId = employeeId;
            this.name = name;
            this.salary = salary >= 0 ? salary : 0;
        }

        public int getEmployeeId() {
            return employeeId;
        }

        public String getName() {
            return name;
        }

        public double getSalary() {
            return salary;
        }

        public boolean setSalary(double salary) {
            if (salary < 0) {
                return false;
            }
            this.salary = salary;
            return true;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int id = sc.nextInt();
        String name = sc.next();
        double initialSalary = sc.nextDouble();
        double newSalary = sc.nextDouble();

        Employee emp = new Employee(id, name, initialSalary);
        if (!emp.setSalary(newSalary)) {
            System.out.println("Invalid Salary");
        }
        System.out.printf("%.2f%n", emp.getSalary());
    }
}


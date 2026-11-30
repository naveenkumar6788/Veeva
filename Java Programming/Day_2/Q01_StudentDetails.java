// Q1. Student Details - Easy
//
// Problem:
// Create a Student class with private roll number, name and marks.
// Initialize them through a constructor and provide a method to display the details.
// Read one student's data and display it in the specified order.
//
// Input: Roll number, name, marks
// Expected Output:
// RollNo: value
// Name: value
// Marks: value
//
// Test Cases:
// Input: 101 Ravi 86.5
// Output:
// RollNo: 101
// Name: Ravi
// Marks: 86.5
//
// Input: 12 Anu 91
// Output:
// RollNo: 12
// Name: Anu
// Marks: 91.0

import java.util.*;

class Student {
    private int rollNo;
    private String name;
    private double marks;

    public Student(int rollNo, String name, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    public void display() {
        System.out.println("RollNo: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
    }
}

public class Q01_StudentDetails {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rollNo = sc.nextInt();
        String name = sc.next();
        double marks = sc.nextDouble();

        Student student = new Student(rollNo, name, marks);
        student.display();
    }
}


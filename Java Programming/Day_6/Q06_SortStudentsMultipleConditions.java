// Q6. Sort Students by Multiple Conditions - Tough
//
// Problem:
// Create a Student class with name and marks.
// Use a lambda Comparator to sort by marks descending, then name ascending for ties.
// Print all students in sorted order.
//
// Input: N followed by name and marks
// Expected Output: Sorted student records
//
// Test Cases:
// Input:
// 4
// Ravi 80
// Anu 95
// Balu 80
// Maya 95
// Output:
// Anu 95
// Maya 95
// Balu 80
// Ravi 80
//
// Input:
// 2
// Zed 70
// Amy 70
// Output:
// Amy 70
// Zed 70

import java.util.*;

public class Q06_SortStudentsMultipleConditions {
    static class Student {
        String name;
        int marks;

        Student(String name, int marks) {
            this.name = name;
            this.marks = marks;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        List<Student> students = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String name = sc.next();
            int marks = sc.nextInt();
            students.add(new Student(name, marks));
        }

        students.sort((a, b) -> {
            if (a.marks != b.marks) {
                return Integer.compare(b.marks, a.marks);
            }
            return a.name.compareTo(b.name);
        });

        students.forEach(s -> System.out.println(s.name + " " + s.marks));
    }
}


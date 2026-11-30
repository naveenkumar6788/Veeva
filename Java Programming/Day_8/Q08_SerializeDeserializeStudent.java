// Q8. Serialize and Deserialize Student - Tough
//
// Problem:
// Create a Serializable Student class with roll number, name and marks.
// Read student details, serialize the object to a file using ObjectOutputStream,
// then deserialize it using ObjectInputStream and print the recovered details.
// Handle IOException and ClassNotFoundException. Use serialVersionUID.
//
// Input: File path; roll number, name, marks
// Expected Output: Recovered student details or Serialization Error
//
// Test Cases:
// Input: student.dat 101 Ravi 88.5
// Output: 101 Ravi 88.5
//
// Input: invalid-path/student.dat 101 Anu 90
// Output: Serialization Error

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.*;

public class Q08_SerializeDeserializeStudent {
    static class Student implements Serializable {
        private static final long serialVersionUID = 1L;

        int rollNo;
        String name;
        double marks;

        Student(int rollNo, String name, double marks) {
            this.rollNo = rollNo;
            this.name = name;
            this.marks = marks;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String filePath = sc.next();
        int rollNo = sc.nextInt();
        String name = sc.next();
        double marks = sc.nextDouble();

        Student student = new Student(rollNo, name, marks);

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(student);
        } catch (IOException e) {
            System.out.println("Serialization Error");
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {
            Student recovered = (Student) ois.readObject();
            System.out.println(recovered.rollNo + " " + recovered.name + " " + recovered.marks);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Serialization Error");
        }
    }
}


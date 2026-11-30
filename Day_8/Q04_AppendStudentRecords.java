// Q4. Append Student Records - Moderate
//
// Problem:
// Read a file path and N student records (roll number and name).
// Append each record as one line in the format rollNumber,name using BufferedWriter.
// Do not overwrite existing content. Print Records Appended or File Error.
//
// Input: File path; N; N records
// Expected Output: Status message
//
// Test Cases:
// Input:
// students.txt
// 2
// 101 Ravi
// 102 Anu
// Output: Records Appended
//
// Input:
// /invalid-folder/students.txt
// 1
// 103 Sam
// Output: File Error

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class Q04_AppendStudentRecords {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String path = sc.next();
        int n = sc.nextInt();

        List<String> records = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String roll = sc.next();
            String name = sc.next();
            records.add(roll + "," + name);
        }

        File file = new File(path);
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file, true))) {
            for (String record : records) {
                bw.write(record);
                bw.newLine();
            }
            System.out.println("Records Appended");
        } catch (IOException e) {
            System.out.println("File Error");
        }
    }
}


// Q3. Copy Text File - Easy
//
// Problem:
// Read source and destination paths. Copy the source file line by line using
// BufferedReader and BufferedWriter, preserving line breaks.
// If the source does not exist, print Source File Not Found; otherwise print Copy Completed.
//
// Input: Source path and destination path
// Expected Output: Copy Completed or Source File Not Found
//
// Test Cases:
// Input: source.txt destination.txt (source contains two lines: Hello / Java)
// Output: Copy Completed
//
// Input: absent.txt copy.txt
// Output: Source File Not Found

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class Q03_CopyTextFile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String sourcePath = sc.next();
        String destPath = sc.next();

        File source = new File(sourcePath);
        if (!source.exists() || !source.isFile()) {
            System.out.println("Source File Not Found");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(source));
             BufferedWriter bw = new BufferedWriter(new FileWriter(destPath))) {
            String line;
            boolean first = true;
            while ((line = br.readLine()) != null) {
                if (!first) {
                    bw.newLine();
                }
                bw.write(line);
                first = false;
            }
            System.out.println("Copy Completed");
        } catch (IOException e) {
            System.out.println("Source File Not Found");
        }
    }
}


// Q7. Merge Two Text Files - Moderate
//
// Problem:
// Read two source file paths and one destination path.
// Copy the contents of the first file followed by the second file into the destination,
// inserting a newline between files when needed.
// If either source is missing, do not create or overwrite the destination and print Source File Not Found.
//
// Input: Two source paths and destination path
// Expected Output: Merge Completed or Source File Not Found
//
// Test Cases:
// Input: a.txt contains Alpha; b.txt contains Beta
// Output: Merge Completed
//
// Input: a.txt exists; missing.txt absent
// Output: Source File Not Found

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.util.*;

public class Q07_MergeTwoTextFiles {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String src1Path = sc.next();
        String src2Path = sc.next();
        String destPath = sc.next();

        File src1 = new File(src1Path);
        File src2 = new File(src2Path);
        if (!src1.exists() || !src1.isFile() || !src2.exists() || !src2.isFile()) {
            System.out.println("Source File Not Found");
            return;
        }

        try {
            String content1 = Files.readString(src1.toPath());
            String content2 = Files.readString(src2.toPath());

            try (BufferedWriter bw = new BufferedWriter(new FileWriter(destPath, false))) {
                bw.write(content1);
                if (!content1.isEmpty() && !content2.isEmpty() && !content1.endsWith("\n")) {
                    bw.newLine();
                }
                bw.write(content2);
            }
            System.out.println("Merge Completed");
        } catch (IOException e) {
            System.out.println("Source File Not Found");
        }
    }
}


// Q9. Filter File Lines by Keyword - Moderate
//
// Problem:
// Read an input file, an output file and a keyword.
// Copy only lines containing the keyword (case-insensitive) using BufferedReader and BufferedWriter.
// Preserve original line text. Print Filter Completed or File Error.
//
// Input: Input path; output path; keyword
// Expected Output: Status message; output contains matching lines
//
// Test Cases:
// Input: in.txt out.txt java
// Output: Filter Completed
//
// Input: absent.txt out.txt java
// Output: File Error

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class Q09_FilterFileLinesKeyword {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String inputPath = sc.next();
        String outputPath = sc.next();
        String keyword = sc.next();

        File inputFile = new File(inputPath);
        if (!inputFile.exists() || !inputFile.isFile()) {
            System.out.println("File Error");
            return;
        }

        String lowerKeyword = keyword.toLowerCase();
        try (BufferedReader br = new BufferedReader(new FileReader(inputFile));
             BufferedWriter bw = new BufferedWriter(new FileWriter(outputPath))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.toLowerCase().contains(lowerKeyword)) {
                    bw.write(line);
                    bw.newLine();
                }
            }
            System.out.println("Filter Completed");
        } catch (IOException e) {
            System.out.println("File Error");
        }
    }
}


// Q2. Count Lines, Words and Characters - Moderate
//
// Problem:
// Read a text file using BufferedReader. Count lines, whitespace-separated words
// and characters excluding line-terminator characters. Print all three counts.
// Handle a missing file by printing File Not Found.
//
// Input: File path; file contents supplied in test setup
// Expected Output: Lines: count; Words: count; Characters: count, or File Not Found
//
// Test Cases:
// Input file contents:
// Java is fun
// Learn daily
// Output:
// Lines: 2
// Words: 5
// Characters: 22
//
// Input: missing.txt
// Output: File Not Found

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class Q02_CountLinesWordsCharacters {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String path = sc.hasNextLine() ? sc.nextLine().trim() : "";
        File file = new File(path);

        if (!file.exists() || !file.isFile()) {
            System.out.println("File Not Found");
            return;
        }

        int lines = 0;
        int words = 0;
        int characters = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                lines++;
                characters += line.length();
                String trimmed = line.trim();
                if (!trimmed.isEmpty()) {
                    words += trimmed.split("\\s+").length;
                }
            }
            System.out.println("Lines: " + lines);
            System.out.println("Words: " + words);
            System.out.println("Characters: " + characters);
        } catch (IOException e) {
            System.out.println("File Not Found");
        }
    }
}


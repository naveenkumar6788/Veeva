// Q5. Search a Word in a File - Easy
//
// Problem:
// Read a file path and a search word. Read the file line by line and count
// case-insensitive whole-word occurrences. Print the count or File Not Found.
//
// Input: File path; search word
// Expected Output: Occurrence count or File Not Found
//
// Test Cases:
// Input file contents:
// Java is fun. Java is powerful.
// I learn java.
// Search word: java
// Output: 3
//
// Input: missing.txt data
// Output: File Not Found

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Q05_SearchWordInFile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String path = sc.next();
        String word = sc.next();

        File file = new File(path);
        if (!file.exists() || !file.isFile()) {
            System.out.println("File Not Found");
            return;
        }

        Pattern pattern = Pattern.compile("\\b" + Pattern.quote(word) + "\\b", Pattern.CASE_INSENSITIVE);
        int count = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                Matcher matcher = pattern.matcher(line);
                while (matcher.find()) {
                    count++;
                }
            }
            System.out.println(count);
        } catch (IOException e) {
            System.out.println("File Not Found");
        }
    }
}


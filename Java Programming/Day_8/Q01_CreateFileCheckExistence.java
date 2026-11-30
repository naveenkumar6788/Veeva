// Q1. Create File and Check Existence - Easy
//
// Problem:
// Read a file path. Use the File class to create the file if it does not exist.
// Print Created if creation succeeds, Already Exists if it exists,
// or Unable to Create if an I/O error occurs.
//
// Input: File path
// Expected Output: Status message
//
// Test Cases:
// Input: notes.txt (file absent)
// Output: Created
//
// Input: notes.txt (file already present)
// Output: Already Exists

import java.io.File;
import java.io.IOException;
import java.util.*;

public class Q01_CreateFileCheckExistence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String path = sc.hasNextLine() ? sc.nextLine().trim() : "";

        File file = new File(path);
        if (file.exists()) {
            System.out.println("Already Exists");
            return;
        }

        try {
            if (file.createNewFile()) {
                System.out.println("Created");
            } else {
                System.out.println("Already Exists");
            }
        } catch (IOException e) {
            System.out.println("Unable to Create");
        }
    }
}


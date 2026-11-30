// Q10. Safe File Update with Backup - Easy
//
// Problem:
// Read a source file path and replacement text. If the source exists, copy its original
// contents to a sibling backup file named original-name.bak, then overwrite the source
// with the replacement text. If the source does not exist, print File Not Found.
// Print Updated with Backup after success.
//
// Input: File path; replacement text
// Expected Output: Status message
//
// Test Cases:
// Input:
// notes.txt
// Updated notes
// Output: Updated with Backup
//
// Input:
// absent.txt
// New text
// Output: File Not Found

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.*;

public class Q10_SafeFileUpdateBackup {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String path = sc.hasNextLine() ? sc.nextLine().trim() : "";
        String replacement = sc.hasNextLine() ? sc.nextLine() : "";

        File source = new File(path);
        if (!source.exists() || !source.isFile()) {
            System.out.println("File Not Found");
            return;
        }

        File backup = new File(source.getParentFile(), source.getName() + ".bak");
        try {
            Files.copy(source.toPath(), backup.toPath(), StandardCopyOption.REPLACE_EXISTING);
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(source, false))) {
                bw.write(replacement);
            }
            System.out.println("Updated with Backup");
        } catch (IOException e) {
            System.out.println("File Error");
        }
    }
}


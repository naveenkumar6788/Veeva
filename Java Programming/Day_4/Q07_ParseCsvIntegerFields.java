// Q7. Parse CSV Integer Fields - Moderate
//
// Problem:
// Read one comma-separated line of integers. Parse each field, calculate the sum,
// and handle malformed or empty fields by printing Invalid Data. Do not terminate abruptly.
//
// Input: CSV line
// Expected Output: Sum or Invalid Data
//
// Test Cases:
// Input: 10,20,30
// Output: 60
//
// Input: 10,abc,30
// Output: Invalid Data

import java.util.*;

public class Q07_ParseCsvIntegerFields {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.hasNextLine() ? sc.nextLine() : "";

        if (line.trim().isEmpty()) {
            System.out.println("Invalid Data");
            return;
        }

        String[] fields = line.split(",", -1);
        long sum = 0;

        try {
            for (String field : fields) {
                String trimmed = field.trim();
                if (trimmed.isEmpty()) {
                    throw new NumberFormatException("Empty field");
                }
                sum += Integer.parseInt(trimmed);
            }
            System.out.println(sum);
        } catch (NumberFormatException e) {
            System.out.println("Invalid Data");
        }
    }
}


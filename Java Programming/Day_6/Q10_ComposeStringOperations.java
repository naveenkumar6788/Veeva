// Q10. Compose String Operations - Moderate
//
// Problem:
// Read a string and use lambda expressions with Function<String,String>
// to trim it, convert it to uppercase and replace internal runs of spaces with a single hyphen.
// Print the transformed string.
//
// Input: One line of text
// Expected Output: Normalized uppercase hyphen-separated string
//
// Test Cases:
// Input:   veeva   systems java
// Output: VEEVA-SYSTEMS-JAVA
//
// Input: Java
// Output: JAVA

import java.util.*;
import java.util.function.Function;

public class Q10_ComposeStringOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.hasNextLine() ? sc.nextLine() : "";

        Function<String, String> trimFn = s -> s.trim();
        Function<String, String> upperFn = s -> s.toUpperCase();
        Function<String, String> hyphenFn = s -> s.replaceAll("\\s+", "-");

        Function<String, String> pipeline = trimFn.andThen(upperFn).andThen(hyphenFn);
        System.out.println(pipeline.apply(line));
    }
}


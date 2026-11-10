// Q4. String Rotation Check - Easy
//
// Problem:
// Read two strings A and B. Determine whether B is a rotation of A.
// Strings are case-sensitive. Print Yes or No.
//
// Input: Two strings
// Expected Output: Yes or No
//
// Test Cases:
// Input: waterbottle erbottlewat
// Output: Yes
//
// Input: abc acb
// Output: No

import java.util.*;

public class Q04_StringRotationCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String a = sc.next();
        String b = sc.next();

        if (a.length() == b.length() && (a + a).contains(b)) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }
}


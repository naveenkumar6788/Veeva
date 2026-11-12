// Q7. Library Member Types - Tough
//
// Problem:
// Model a library using an abstract Member class with getLoanLimit().
// StudentMember may borrow at most 3 books; FacultyMember at most 10.
// Read member type and requested number of books.
// Use polymorphism to determine whether the request is Allowed or Denied.
//
// Input: S or F; requested book count
// Expected Output: Allowed or Denied
//
// Test Cases:
// Input: S 3
// Output: Allowed
//
// Input: F 11
// Output: Denied

import java.util.*;

public class Q07_LibraryMemberTypes {
    static abstract class Member {
        abstract int getLoanLimit();
    }

    static class StudentMember extends Member {
        @Override
        int getLoanLimit() {
            return 3;
        }
    }

    static class FacultyMember extends Member {
        @Override
        int getLoanLimit() {
            return 10;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String type = sc.next();
        int requestedBooks = sc.nextInt();

        Member member;
        if ("S".equalsIgnoreCase(type)) {
            member = new StudentMember();
        } else if ("F".equalsIgnoreCase(type)) {
            member = new FacultyMember();
        } else {
            System.out.println("Denied");
            return;
        }

        if (requestedBooks >= 0 && requestedBooks <= member.getLoanLimit()) {
            System.out.println("Allowed");
        } else {
            System.out.println("Denied");
        }
    }
}


// Q6. Multiple Inheritance Through Interfaces - Easy
//
// Problem:
// Create interfaces Printable and Scannable. A MultiFunctionPrinter class implements both
// and provides printDocument() and scanDocument(). Read two document names and display the
// corresponding operation messages by invoking methods through interface references.
//
// Input: Two document names
// Expected Output: Two operation messages
//
// Test Cases:
// Input: Report Invoice
// Output:
// Printing Report
// Scanning Invoice
//
// Input: Notes ID
// Output:
// Printing Notes
// Scanning ID

import java.util.*;

public class Q06_MultipleInheritanceInterfaces {
    interface Printable {
        void printDocument(String documentName);
    }

    interface Scannable {
        void scanDocument(String documentName);
    }

    static class MultiFunctionPrinter implements Printable, Scannable {
        @Override
        public void printDocument(String documentName) {
            System.out.println("Printing " + documentName);
        }

        @Override
        public void scanDocument(String documentName) {
            System.out.println("Scanning " + documentName);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String printDoc = sc.next();
        String scanDoc = sc.next();

        MultiFunctionPrinter mfp = new MultiFunctionPrinter();
        Printable printable = mfp;
        Scannable scannable = mfp;

        printable.printDocument(printDoc);
        scannable.scanDocument(scanDoc);
    }
}


// Q9. Partition Numbers by Predicate - Tough
//
// Problem:
// Read N integers. Use a Predicate<Integer> lambda and collection operations
// to partition values into prime and non-prime groups.
// Print prime numbers ascending on the first line and non-prime numbers ascending on the second.
// Treat numbers below 2 as non-prime.
//
// Input: N followed by N integers
// Expected Output: Two sorted lines: primes, non-primes
//
// Test Cases:
// Input:
// 7
// 1 2 3 4 5 8 9
// Output:
// 2 3 5
// 1 4 8 9
//
// Input:
// 4 -1 0 1 10
// Output:
// None
// -1 0 1 10

import java.util.*;
import java.util.function.Predicate;

public class Q09_PartitionNumbersPredicate {
    private static String formatList(List<Integer> list) {
        if (list.isEmpty()) {
            return "None";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            if (i > 0) {
                sb.append(" ");
            }
            sb.append(list.get(i));
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        List<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            numbers.add(sc.nextInt());
        }

        Predicate<Integer> isPrime = num -> {
            if (num < 2) {
                return false;
            }
            for (int d = 2; d * d <= num; d++) {
                if (num % d == 0) {
                    return false;
                }
            }
            return true;
        };

        List<Integer> primes = new ArrayList<>();
        List<Integer> nonPrimes = new ArrayList<>();
        numbers.forEach(num -> {
            if (isPrime.test(num)) {
                primes.add(num);
            } else {
                nonPrimes.add(num);
            }
        });

        Collections.sort(primes);
        Collections.sort(nonPrimes);

        System.out.println(formatList(primes));
        System.out.println(formatList(nonPrimes));
    }
}


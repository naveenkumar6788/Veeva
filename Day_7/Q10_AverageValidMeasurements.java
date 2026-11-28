// Q10. Average of Valid Measurements - Moderate
//
// Problem:
// Read N sensor measurements as decimal values. Ignore negative readings and readings above 100.
// Use streams to calculate the average of valid readings to two decimals.
// If no valid reading exists, print No Valid Data.
//
// Input: N followed by N decimal readings
// Expected Output: Average or No Valid Data
//
// Test Cases:
// Input:
// 5
// 20 30 -1 110 50
// Output: 33.33
//
// Input:
// 3 -5 120 -1
// Output: No Valid Data

import java.util.*;

public class Q10_AverageValidMeasurements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        List<Double> readings = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            readings.add(sc.nextDouble());
        }

        OptionalDouble avg = readings.stream()
                .mapToDouble(Double::doubleValue)
                .filter(v -> v >= 0 && v <= 100)
                .average();

        if (avg.isPresent()) {
            System.out.printf("%.2f%n", avg.getAsDouble());
        } else {
            System.out.println("No Valid Data");
        }
    }
}


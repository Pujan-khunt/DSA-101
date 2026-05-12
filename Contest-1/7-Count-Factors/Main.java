import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input for N
        long n = sc.nextLong();

        // =========================
        // Logic
        // =========================
        // We need to count the number of positive divisors of N.
        //
        // A divisor is a number that divides N exactly.
        //
        // Example:
        // N = 12
        // Divisors = 1, 2, 3, 4, 6, 12
        // Total = 6
        //
        // ---------------------------------------------------
        // Brute Force Approach:
        // Check all numbers from 1 to N.
        // If n % i == 0, then i is a divisor.
        //
        // Time Complexity = O(N)
        // This is too slow because N can be as large as 10^12.
        // ---------------------------------------------------
        //
        // Optimized Observation:
        // Divisors always appear in pairs.
        //
        // Example:
        // 12 = 1 × 12
        // 12 = 2 × 6
        // 12 = 3 × 4
        //
        // If i divides N, then (N / i) is also a divisor.
        //
        // Therefore, we only need to check up to sqrt(N).
        //
        // For each divisor i:
        //
        // 1. If i != N / i
        // -> We found two distinct divisors: i and N / i
        // -> Add 2 to the count.
        //
        // 2. If i == N / i
        // -> This happens when i * i == N
        // -> Perfect square case.
        // -> Count only once.
        //
        // Example:
        // N = 36
        // Divisor pairs:
        // 1 and 36
        // 2 and 18
        // 3 and 12
        // 4 and 9
        // 6 and 6 <-- same divisor, count once

        long factorCount = 0;

        // Check all numbers from 1 to sqrt(N)
        // Condition i * i <= n avoids using Math.sqrt().
        // TODO: Why is Math.sqrt() is not ideal?
        for (long i = 1; i * i <= n; i++) {

            // If i divides n exactly, then i is a divisor
            if (n % i == 0) {

                // Perfect square case:
                // i and n / i are the same number
                if (i == n / i) {
                    factorCount++;
                } else {
                    // Two distinct divisors found:
                    // i and n / i
                    factorCount += 2;
                }
            }
        }

        // Print the total number of divisors
        System.out.println(factorCount);
    }
}

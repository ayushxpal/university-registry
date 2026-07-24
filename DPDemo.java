public class DPDemo {
    // 1. Raw Recursion (No caching - O(2^N) time complexity)
    public static long fibRecursive(int n) {
        if (n <= 1) {
            return n;
        }
        return fibRecursive(n - 1) + fibRecursive(n - 2);
    }

    // 2. Top-Down DP (Memoization - O(N) time complexity)
    public static long fibMemoization(int n, long[] cache) {
        if (n <= 1) {
            return n;
        }
        // If we have already calculated this subproblem, return it instantly!
        if (cache[n] != 0) {
            return cache[n];
        }
        // Otherwise, calculate and store it in the cache
        cache[n] = fibMemoization(n - 1, cache) + fibMemoization(n - 2, cache);
        return cache[n];
    }

    // 3. Bottom-Up DP (Tabulation - O(N) time and O(1) space complexity)
    public static long fibTabulation(int n) {
        if (n <= 1) {
            return n;
        }
        long prev2 = 0; // F(0)
        long prev1 = 1; // F(1)
        long current = 0;

        for (int i = 2; i <= n; i++) {
            current = prev1 + prev2; // F(i) = F(i-1) + F(i-2)
            prev2 = prev1; // Move pointers forward
            prev1 = current;
        }
        return current;
    }

    public static void main(String[] args) {
        int n = 40; // We use 40 to see the speed difference clearly. (50 would freeze recursive version!)

        // Test 1: Raw Recursion
        System.out.println("--- 1. Raw Recursion (No DP) ---");
        long startTime = System.currentTimeMillis();
        long resultRec = fibRecursive(n);
        long endTime = System.currentTimeMillis();
        System.out.println("F(" + n + ") = " + resultRec);
        System.out.println("Time taken: " + (endTime - startTime) + " ms");

        // Test 2: Memoization (Top-Down DP)
        System.out.println("\n--- 2. Memoization (Top-Down DP) ---");
        startTime = System.currentTimeMillis();
        long[] cache = new long[n + 1];
        long resultMemo = fibMemoization(n, cache);
        endTime = System.currentTimeMillis();
        System.out.println("F(" + n + ") = " + resultMemo);
        System.out.println("Time taken: " + (endTime - startTime) + " ms");

        // Test 3: Tabulation (Bottom-Up DP)
        System.out.println("\n--- 3. Tabulation (Bottom-Up DP) ---");
        startTime = System.currentTimeMillis();
        long resultTab = fibTabulation(n);
        endTime = System.currentTimeMillis();
        System.out.println("F(" + n + ") = " + resultTab);
        System.out.println("Time taken: " + (endTime - startTime) + " ms");
    }
}

class Solution {
    int countStrings(int n) {
        return solve(n, 1, 2);
    }

    int solve(int n, int zero, int one) {
        if (n == 0) {
            return zero;
        }

        if (n == 1) {
            return one;
        }

        return solve(n - 1, one, zero + one);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
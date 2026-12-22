class Solution {
    public int countGoodNumbers(long n) {

        long even = (n + 1) / 2;
        long odd = n / 2;

        long mod = 1000000007;

        long a = power(5, even, mod);
        long b = power(4, odd, mod);

        return (int) ((a * b) % mod);
    }

    public long power(long x, long n, long mod) {

        if (n == 0) {
            return 1;
        }

        long half = power(x, n / 2, mod);
        long ans = (half * half) % mod;

        if (n % 2 == 1) {
            ans = (ans * x) % mod;
        }

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
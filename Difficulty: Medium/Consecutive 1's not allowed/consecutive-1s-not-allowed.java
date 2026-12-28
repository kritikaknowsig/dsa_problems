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
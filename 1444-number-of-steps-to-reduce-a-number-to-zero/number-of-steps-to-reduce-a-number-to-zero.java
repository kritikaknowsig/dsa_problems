class Solution {
    // using recursion
    public int numberOfSteps(int num) {

        if (num == 0) {// base case
            return 0;
        }

        if (num % 2 == 0) {
            return 1 + numberOfSteps(num / 2);
        }

        return 1 + numberOfSteps(num - 1);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
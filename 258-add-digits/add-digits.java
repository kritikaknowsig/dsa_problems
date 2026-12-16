class Solution {
    public int addDigits(int num) {

        if (num <= 9) {
            return num;
        }

        int lastdig = num % 10;

        return addDigits(lastdig + addDigits(num / 10));
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
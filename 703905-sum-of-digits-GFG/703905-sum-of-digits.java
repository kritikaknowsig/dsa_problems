class Solution {
  public int sumOfDigits(int n) {
    // using recursion
    if (n == 0) {
      return 0;
    }

    int lastDigit = n % 10;

    return lastDigit + sumOfDigits(n / 10);
  }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
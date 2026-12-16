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
class Solution {
  int countStrings(int n) {
    
    return solve(n, 1, 2);// using recursion
  }

  public int solve(int n, int zero, int one) {

    // base case
    if (n == 0) {
      return zero;
    }
    if (n == 1) {
      return one;
    }

    return solve(n - 1, one, zero + one);
  }
}
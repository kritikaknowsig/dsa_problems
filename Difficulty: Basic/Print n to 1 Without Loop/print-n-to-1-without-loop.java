class Solution {
  public void printNos(int n) {
    // with recursion
    if (n == 1) {
      System.out.print(n);
      return;
    }
    System.out.print(n + " ");
    printNos(n-1);
  }
}
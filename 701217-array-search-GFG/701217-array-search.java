class Solution {
    // using recursion
  public int search(int arr[], int x) {
    return check(arr, x, 0);
  }
  public static int check(int[] arr, int x, int i) {
    if (i == arr.length) {
      return -1;
    }
    if (arr[i] == x) {
      return i;
    }
    return check(arr, x, i + 1);
  }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
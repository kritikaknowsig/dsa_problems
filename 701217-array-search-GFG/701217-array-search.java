class Solution {

  public int search(int arr[], int x) {
    // using recursion
    return solve(arr, x, 0);
  }

  public int solve(int[] arr, int x, int index) {
      
    if (index == arr.length) { // base case
      return -1;
    }
    
    if (arr[index] == x) {
      return index;
    }

    return solve(arr , x , index+1);
  }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
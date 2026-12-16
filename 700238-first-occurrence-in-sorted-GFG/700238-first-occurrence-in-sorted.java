class Solution {// using recursion
    public int check(int [] arr , int k , int i ){
        if(i==arr.length){// base case
            return -1;
        }
        if(arr[i]==k){
            return i;
        }
        return check(arr,k,i+1);
    }
    public int firstSearch(int[] arr, int k) {
        return check(arr,k,0);
        
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
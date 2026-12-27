class Solution {
    public int climbStairs(int n) {
        if ( n == 0  || n == 1) {
            return 1;
        }
        return helper(n , 1 ,1 );
    }

    public int helper(int n , int one , int two){
        if( n == 1){
            return two;
        }
        return helper(n-1, two , one+two);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
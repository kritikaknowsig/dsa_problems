class Solution {
    int factorial(int n) {
        // using recursion
        if(n==0){
            return 1;
        }
        int fn1 = factorial(n-1);
        int fn = n * factorial(n-1);
        return fn;
        
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
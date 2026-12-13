class Solution {
    public void printTillN(int n) {
        //with recursion
        if(n == 1){
            System.out.print(n + " ");
            return;
        }
        printTillN(n-1);
        System.out.print(n + " ");
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
class Solution {
    public int countFriendsPairings(int n) {
        // using recursion 
        
        if(n == 1 || n == 2){ // base case 
            return n;
        }
        
        int fnm1 = countFriendsPairings(n-1);
        int fnm2 = countFriendsPairings(n-2);
        int pairing = (n-1) * fnm2;
        return fnm1 + pairing; // total ways 
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
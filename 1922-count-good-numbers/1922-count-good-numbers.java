class Solution {
    public int countGoodNumbers(long n) {
        long evenindx = (n+1)/2;
        long oddindx = (n/2);
      return (int) ((power(5, evenindx) * power(4, oddindx)) % 1000000007);

    }
    long power (long a , long b ){
        if(b == 0){ // base case 
            return 1;
        }
        long half = power(a,b/2);
        long ans = ( half * half) % 1000000007;

        if(b%2!=0){
            ans = (ans*a)% 1000000007;
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
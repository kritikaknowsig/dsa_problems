class Solution {
    public void reverseString(char[] s) {
        //using recursion
        int start = 0;
        int end = s.length-1;
        
        check(s,start,end);
    }

    public void check(char[] s , int start , int end){
       
        if(start >= end){
            return;
        }


        char temp = s[start];
        s[start] = s[end];
        s[end] = temp;
        start++;
        end--;
        check(s,start ,end);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna
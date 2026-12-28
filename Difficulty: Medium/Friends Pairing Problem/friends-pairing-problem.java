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

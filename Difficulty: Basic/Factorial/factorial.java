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

class Solution {
    public int trailingZeroes(int n) {
        int fact = 1;
        int count = 0;
        for(int i=n; i>0; i--){
            fact = fact*i;
        }
        while(n >= 5){
            n = n/5;
            count = count+n;
        }
        return count;
    }
}
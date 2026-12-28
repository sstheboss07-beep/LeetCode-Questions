class Solution {
    public int smallestRepunitDivByK(int k) {
        int num = 1;
        long x =0;
        if(k % 2 == 0 || k % 5 == 0){
            return -1;
        }
        for(int i=0; i<k; i++){
            x = (x * 10 + 1) % k;
        if(x == 0){
            return i+1;
        }
        }
        return -1;
    }
}
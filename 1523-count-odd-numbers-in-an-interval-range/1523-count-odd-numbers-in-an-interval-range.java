class Solution {
    public int countOdds(int low, int high) {
        if(low%2==0 && high%2==0){
            int ans = high-low;
            return ans/2;
        }
        else if(low%2!=0 && high%2==0 ||low%2==0 && high%2!=0){
            int ans = high-low;
            return (ans+1)/2;
        }
        else{
            int ans = high-low;
            return (ans+2)/2;
        }
    }
}
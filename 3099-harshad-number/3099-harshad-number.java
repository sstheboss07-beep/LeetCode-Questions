class Solution {
    public int sumOfTheDigitsOfHarshadNumber(int x) {
        int n = x;
        int last=0;
        int sum =0;
        while(x>0){
            last = x%10;
            x = x/10;
            sum = sum+last;
        }
        if(n%sum == 0){
            return sum;
        }
        else{
            return -1;
        }
    }
}
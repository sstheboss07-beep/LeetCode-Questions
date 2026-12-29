class Solution {
    public int maxProfit(int[] prices) {
       int num = 0;
        int largest = 0;
        int min = prices[0];

        for(int i=1; i<prices.length; i++){
            if(prices[i] < min){
                min = prices[i];
            }

            num = prices[i] - min;

            if(num > largest){
                largest = num;
            }
        }
        return largest;
    }
}
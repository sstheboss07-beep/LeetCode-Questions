class Solution {
    public int majorityElement(int[] nums) {
        int a = nums[0];
        int counta = 0;

        for(int i = 0; i < nums.length; i++){
            if(counta == 0){
                a = nums[i];
            }

            if(a == nums[i]){
                counta++;
            }
            else{
                counta--;
            }
        }
        return a;
    }
}
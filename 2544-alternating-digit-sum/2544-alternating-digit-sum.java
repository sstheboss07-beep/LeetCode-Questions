class Solution {
    public int alternateDigitSum(int n) {
        int sum = 0;
        int sign = 1;
        String s = String.valueOf(n);

        for (int i = 0; i < s.length(); i++) {
            int digit = s.charAt(i) - '0';

            sum = sum + (sign * digit);
            sign = -sign;
        }

        return sum;
    }
}
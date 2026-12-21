class Solution {
    public String convertDateToBinary(String date) {
    String[] arr = date.split("-");
    String year = arr[0];
    String month = arr[1];
    String day = arr[2];
    String y = Integer.toBinaryString(Integer.parseInt(year));
    String m = Integer.toBinaryString(Integer.parseInt(month));
    String d = Integer.toBinaryString(Integer.parseInt(day));
    return y +"-"+ m +"-"+ d;
    }
}
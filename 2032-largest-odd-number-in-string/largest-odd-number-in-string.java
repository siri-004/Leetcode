class Solution {
    public String largestOddNumber(String num) {
        char[] digits=num.toCharArray();
        int right=digits.length-1;
        if(right<0)return "";
        while(right>=0){
            if((digits[right]-'0')%2==0){
                right--;
            }
            else{
                return num.substring(0,right+1);
            }
            
        }
        return "";
    }
}
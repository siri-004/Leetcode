class Solution {
    public String removeDigit(String number, char digit) {
        for(int i=0;i<number.length();i++){
            if(number.charAt(i)==digit){
                if(i+1<number.length()&&number.charAt(i+1)>digit){
                    String s1=number.substring(0,i);
                    String s2=number.substring(i+1);
                    return s1+s2;
                }
            }
        }
        int i=number.lastIndexOf(digit);
        return number.substring(0,i)+number.substring(i+1);
    }
}
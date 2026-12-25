class Solution {
    public int largestInteger(int n, int s) {
        if(s>9*n){
            return -1;
        }
        if(s==0){
            return 0;
        }
        StringBuilder sb = new StringBuilder();
        while(s>0){
            int digit=Math.min(9,s);
            sb.append(digit);
            s=s-digit;
        }
        while(sb.length()<n){
            sb.append(0);
        }
        return Integer.parseInt(sb.toString());

    }
}
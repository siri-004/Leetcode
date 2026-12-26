class Solution {
    public int maximizeExpressionOfThree(int[] nums) {
        int a=Integer.MIN_VALUE,b=Integer.MIN_VALUE,c=Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++){
            int n=nums[i];
            if(n>=a){
                b=a;
                a=n;
            }
            else if(n>b){
                b=n;
            }
            c=Math.min(c,n);
        }
        return (a+b)-c;
    }
}
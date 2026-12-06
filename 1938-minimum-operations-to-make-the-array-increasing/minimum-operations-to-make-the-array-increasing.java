class Solution {
    public int minOperations(int[] nums) {
        int count=0;
        if(nums.length==1){
            return 0;
        }
        for(int i=0;i<nums.length-1;i++){
            if(nums[i]<nums[i+1]){
                continue;
            }
            else{
                int diff=nums[i]-nums[i+1];
                nums[i+1]+=diff+1;
                count+=diff+1;
            }
        }
        return count;
    }
}
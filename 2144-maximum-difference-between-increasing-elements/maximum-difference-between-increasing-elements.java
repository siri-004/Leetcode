class Solution {
    public int maximumDifference(int[] nums) {
        int min=nums[0];
        int ans=0;
        for(int i=1;i<nums.length;i++){
            if(nums[i]>min){
                int dis=nums[i]-min;
                ans=Math.max(ans,dis);
            }
            min=Math.min(nums[i],min);
        }
        if(ans==0){
            return -1;
        }
        return ans;
    }
}
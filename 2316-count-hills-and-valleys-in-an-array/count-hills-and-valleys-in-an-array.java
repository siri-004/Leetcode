class Solution {
    public int countHillValley(int[] nums) {
        int count=0;
        for(int i=1;i<nums.length-1;i++){
            if(nums[i]==nums[i-1]){
                continue;
            }
            int j=i+1;
            while(j<nums.length&&nums[i]==nums[j]){
                j++;
            }
            if(j==nums.length){
                continue;
            }
            if(nums[i]>nums[i-1]&&nums[i]>nums[j]){
                count++;
            }
            else if(nums[i]<nums[i-1]&&nums[i]<nums[j]){
                count++;
            }
        }
        return count;
    }
}
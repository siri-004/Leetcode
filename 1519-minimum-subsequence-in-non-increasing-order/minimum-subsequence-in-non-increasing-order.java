class Solution {
    public List<Integer> minSubsequence(int[] nums) {
        Arrays.sort(nums);
        int total=0;
        for(int i=0;i<nums.length;i++){
            total+=nums[i];
        }
        ArrayList<Integer>ans=new ArrayList<>();
        int sum=0;
        for(int i=nums.length-1;i>=0;i--){
            sum+=nums[i];
            ans.add(nums[i]);
            if(sum>total-sum){
                break;
            }
        }
        return ans;
    }
}
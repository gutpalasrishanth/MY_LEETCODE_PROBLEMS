class Solution {
    int dp[];
    int ans(int nums[],int idx){
        if(idx>=nums.length){
            return 0;
        }
        if(dp[idx]!=-1){
            return dp[idx];
        }
        int pick=nums[idx]+ans(nums,idx+2);
        int n_pick=ans(nums,idx+1);
        return dp[idx]=Math.max(pick,n_pick);
    }
    public int rob(int[] nums) {
        dp=new int[nums.length];
        Arrays.fill(dp,-1);
        return ans(nums,0);
    }
}
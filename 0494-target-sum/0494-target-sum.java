class Solution {
    int fun(int[] nums,int idx,int sum,int tar){
        if(idx>=nums.length){
            if(sum==tar){
                return 1;
            }
            return 0;
        }
        return fun(nums,idx+1,sum+nums[idx],tar) + fun(nums,idx+1,sum-nums[idx],tar);
    }
    public int findTargetSumWays(int[] nums, int target) {
        return fun(nums,0,0,target);
    }
}
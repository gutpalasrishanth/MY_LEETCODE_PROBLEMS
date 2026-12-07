class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int currSum=0;
        int tot=0;
        int maxSum=Integer.MIN_VALUE;
        int minSum=Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++){
            tot+=nums[i];
            currSum+=nums[i];
            minSum=Math.min(currSum,minSum);
            if(currSum>0){
                currSum=0;
            }
        }
        currSum=0;
        for(int i=0;i<nums.length;i++){
            currSum+=nums[i];
            maxSum=Math.max(currSum,maxSum);
            if(currSum<0){
                currSum=0;
            }
        }
        if(maxSum<0){
            return maxSum;
        }
        return Math.max(tot-minSum,maxSum);
    }
}
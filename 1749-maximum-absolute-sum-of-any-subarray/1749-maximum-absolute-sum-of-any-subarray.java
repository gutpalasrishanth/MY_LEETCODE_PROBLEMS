class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int max=Integer.MIN_VALUE;
        int curr=0;
        int min=Integer.MAX_VALUE;
        int curr2=0;
        for(int i=0;i<nums.length;i++){
            curr2+=nums[i];
            curr+=nums[i];
            max=Math.max(curr,max);
            min=Math.min(curr2,min);
            if(curr<0){
                curr=0;
            }
            if(curr2>0){
                curr2=0;
            }
        }
        return Math.max(Math.abs(min),max);
    }
}
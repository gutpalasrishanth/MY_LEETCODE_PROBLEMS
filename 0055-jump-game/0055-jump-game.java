class Solution {
    public boolean canJump(int[] nums) {
        int i=1;
        int max=nums[0];
        while(i<nums.length){
            if(max<i){
                return false;
            }
            max=Math.max(i+nums[i],max);
            i++;
        }
        return true;
    }
}
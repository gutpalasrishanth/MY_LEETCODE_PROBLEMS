class Solution {
    public int firstMissingPositive(int[] nums) {
        
        Arrays.sort(nums);
        int i=0;
        while(i<nums.length&&nums[i]<=0){
            i++;
        }
        int n=1;
        while(i<nums.length&& n==nums[i]){
            while(i<nums.length-1&&nums[i]==nums[i+1]){
                i++;
            }
            i++;n++;
        }
        return n;
    }
}
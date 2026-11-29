class Solution {
    public boolean kLengthApart(int[] nums, int k) {
        int i=0;
        while(i<nums.length && nums[i]!=1){
            i++;
        }
        while(i<nums.length){
            int j=i+1;
            while(j<nums.length && nums[j]==0){
                j++;
            }
            if(j-i-1<k && j<nums.length){
                return false;
            }
            i=j;
        }
        return true;
    }
}
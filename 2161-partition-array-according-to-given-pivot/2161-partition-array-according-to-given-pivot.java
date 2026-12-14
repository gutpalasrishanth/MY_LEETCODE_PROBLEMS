class Solution {
    public int[] pivotArray(int[] nums, int piv) {
        int arr[]=new int[nums.length];
        int k=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]<piv){
                arr[k++]=nums[i];
            }
        }
        for(int i=0;i<nums.length;i++){
            if(nums[i]==piv){
                arr[k++]=nums[i];
            }
        }
        for(int i=0;i<nums.length;i++){
            if(nums[i]>piv){
                arr[k++]=nums[i];
            }
        }
        return arr;
    }
}
class Solution {
    public int maxProduct(int[] nums) {
       int max=Integer.MIN_VALUE;
       int preProd=1;
       int postProd=1;
       for(int i=0;i<nums.length;i++){
            preProd=preProd*nums[i];
            postProd=postProd*nums[nums.length-1-i];
            max=Math.max(max,Math.max(preProd,postProd));
            if(preProd==0){
                preProd=1;
            }
            if(postProd==0){
                postProd=1;
            }
       }
        return max;
    }
}
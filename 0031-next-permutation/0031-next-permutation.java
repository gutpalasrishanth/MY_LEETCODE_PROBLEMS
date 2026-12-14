class Solution {
    public void nextPermutation(int[] arr) {
        int idx=-1;
        for(int i=arr.length-1;i>0;i--){
            if(arr[i]>arr[i-1]){
                idx=i-1;
                for(int j=arr.length-1;j>=0;j--){
                    if(arr[j]>arr[idx]){
                        int temp=arr[idx];
                        arr[idx]=arr[j];
                        arr[j]=temp;
                        break;
                    }
                }
                break;
            }
        }
        int j=arr.length-1;
        idx++;
        while(idx<j){
            int temp=arr[idx];
            arr[idx]=arr[j];
            arr[j]=temp;
            idx++;j--;
        }
    }
}
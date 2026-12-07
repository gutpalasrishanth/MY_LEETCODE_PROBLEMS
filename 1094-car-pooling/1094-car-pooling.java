class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        int arr[]=new int[1001];
        for(int i=0;i<trips.length;i++){
            arr[trips[i][1]]+=trips[i][0];
            arr[trips[i][2]]-=trips[i][0];
        }
        for(int i=1;i<1001;i++){
            arr[i]=arr[i]+arr[i-1];
        }
        for(int i=0;i<1001;i++){
            if(arr[i]>capacity){
                return false;
            }
        }
        return true;
    }
}
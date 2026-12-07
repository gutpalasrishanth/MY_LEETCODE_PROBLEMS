class Solution {
    public int[] corpFlightBookings(int[][] b, int n) {
        int arr[]=new int[n];
        for(int i=0;i<b.length;i++){
            // arr[b[i][0]-1]+=b[i][2];
            // arr[b[i][1]-1]-=b[i][2];
            arr[b[i][0]-1]+=b[i][2];
            if(b[i][1]<n){
                arr[b[i][1]]-=b[i][2];
            }
        }
        for(int i=1;i<n;i++){
            arr[i]=arr[i-1]+arr[i];
        }
        return arr;
    }
}
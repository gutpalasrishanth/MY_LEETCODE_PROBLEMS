class Solution {
    public int timeRequiredToBuy(int[] tic, int k) {
        int ans=0;
        int ele=tic[k];
        for(int i=0;i<=k;i++){
            if(tic[i]<=ele){
                ans+=tic[i];
            }else if(tic[i]>ele){
                ans+=ele;
            }
        }
        for(int i=k+1;i<tic.length;i++){
            if(tic[i]<ele){
                ans+=tic[i];
            }else if(tic[i]>=ele){
                ans+=ele-1;
            }
        }
        return ans;
        // Queue<int[]> q=new LinkedList<>();
        // for(int i=0;i<tic.length;i++){
        //     q.add(new int[]{i,tic[i]});
        // }
        // int ans=0;
        // while(!q.isEmpty()){
        //     int[] arr=q.poll();
        //     arr[1]--;
        //     ans++;
        //     if(arr[0]==k && arr[1]==0){
        //         return ans;
        //     }
        //     if(arr[1]!=0){
        //         q.add(arr);
        //     }
        // }
        // return ans;
    }
}
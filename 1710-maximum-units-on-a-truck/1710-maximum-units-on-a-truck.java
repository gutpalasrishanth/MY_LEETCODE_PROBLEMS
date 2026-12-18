class Solution {
    public int maximumUnits(int[][] box, int size) {
        Arrays.sort(box,(a,b)->b[1]-a[1]);
        int ans=0;
        for(int i=0;i<box.length;i++){
            if(box[i][0]<=size){
                ans+=box[i][0]*box[i][1];
                size-=box[i][0];
            }else{
                ans+=size*box[i][1];
                break;
            }
        }
        return ans;
    }
}
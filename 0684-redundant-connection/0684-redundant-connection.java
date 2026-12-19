class Solution {
    int ans[];
    int parent[];
    int find(int x){
        if(x==parent[x]){
            return parent[x];
        }
        return find(parent[x]);
    }
    void range(int x,int y){
        int rx=find(x);
        int ry=find(y);
        if(rx==ry){
            ans[0]=x;
            ans[1]=y;
        }else{
            parent[rx]=y;
        }
    }
    public int[] findRedundantConnection(int[][] edges) {
        ans=new int[]{-1,-1};
        parent=new int[edges.length+1];
        for(int i=0;i<edges.length+1;i++){
            parent[i]=i;
        }
        for(int i=0;i<edges.length;i++){
            range(edges[i][0],edges[i][1]);
        }
        return ans;
    }
}
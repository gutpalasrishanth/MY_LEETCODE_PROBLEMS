class Solution {
    int[] parent;
    int find(int x){
        if(parent[x]!=x){
            parent[x]=find(parent[x]);
        }
        return parent[x];
    }
    boolean union(int x,int y){
        int rx=find(x);
        int ry=find(y);
        if(rx!=ry){
            parent[rx]=ry;
            return true;
        }
        return false;
    }
    public int findCircleNum(int[][] conn) {
        parent=new int[conn.length];
        for(int i=0;i<conn.length;i++){
            parent[i]=i;
        }
        int c=conn.length;
        for(int i=0;i<conn.length;i++){
            for(int j=0;j<conn[i].length;j++){
                if(conn[i][j]==1){
                    if(union(i,j)){
                        c--;
                    }
                }
            }
        }
        return c;
    }
}
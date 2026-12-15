class Solution {
    void ddffss(ArrayList<ArrayList<Integer>> adj,int curr,boolean vis[]){
        vis[curr]=true;
        for(int i:adj.get(curr)){
            if(vis[i]==false){
                ddffss(adj,i,vis);
            }
        }
    }
    public int findCircleNum(int[][] conn) {
        boolean vis[]=new boolean[conn.length];
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<conn.length;i++){
            ArrayList<Integer> al=new ArrayList<>();
            for(int j=0;j<conn[0].length;j++){
                if(conn[i][j]==1 && i!=j){
                    al.add(j);
                }
            }
            adj.add(al);
        }
        int c=0;
        for(int i=0;i<conn.length;i++){
            if(vis[i]==false){
                ddffss(adj,i,vis);
                c++;
            }
        }
        return c;
    }
}
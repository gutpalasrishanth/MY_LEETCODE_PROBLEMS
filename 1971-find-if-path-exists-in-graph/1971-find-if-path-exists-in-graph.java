class Solution {
    boolean vis[];
    void dfs(ArrayList<ArrayList<Integer>> adj,int curr){
        vis[curr]=true;
        for(int i:adj.get(curr)){
            if(vis[i]==false){
                dfs(adj,i);
            }
        }
    }
    public boolean validPath(int n, int[][] edges, int s, int d) {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            ArrayList<Integer> al=new ArrayList<>();
            adj.add(al);
        }
        for(int i=0;i<edges.length;i++){
            adj.get(edges[i][0]).add(edges[i][1]);
            adj.get(edges[i][1]).add(edges[i][0]);
        }
        vis=new boolean[adj.size()+1];
        dfs(adj,s);
        return vis[s]==vis[d];
    }
}
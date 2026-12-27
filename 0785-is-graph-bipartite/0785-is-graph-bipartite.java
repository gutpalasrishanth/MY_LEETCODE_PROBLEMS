class Solution {
    boolean a=true;
    int col[];
    void bipatite(ArrayList<ArrayList<Integer>> adj,int clr,int curr){
        if(col[curr]!=0){
            if(col[curr]!=clr){
                a=false;
            }
            return;
        }
        col[curr]=clr;
        for(int i:adj.get(curr)){
            if(!a) return;
            bipatite(adj,-clr,i);
        }
    }

    public boolean isBipartite(int[][] graph) {
        a=true;
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<graph.length;i++){
            ArrayList<Integer> al=new ArrayList<>();
            for(int j=0;j<graph[i].length;j++){
                al.add(graph[i][j]);
            }
            adj.add(al);
        }
        col=new int[graph.length];
        for(int i=0;i<graph.length;i++){
            if(col[i]==0){
                bipatite(adj,1,i);
            }
            if(!a){
                return false;
            }
        }
        return a;
    }
}
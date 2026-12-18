class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        List<Integer> ans=new ArrayList<>();
        ArrayList<ArrayList<Integer>> al=new ArrayList<>();
        for(int i=0;i<graph.length;i++){
            al.add(new ArrayList<>());
        }
        for(int i=0;i<graph.length;i++){
            for(int j=0;j<graph[i].length;j++){
                al.get(graph[i][j]).add(i);
            }
        }
        int indeg[]=new int[graph.length];
        for(int i=0;i<graph.length;i++){
            for(int j=0;j<al.get(i).size();j++){
                indeg[al.get(i).get(j)]++;
            }
        }
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<indeg.length;i++){
            if(indeg[i]==0){
                q.add(i);
            }
        }
        while(!q.isEmpty()){
            int cur=q.poll();
            ans.add(cur);
            for(int i:al.get(cur)){
                indeg[i]--;
                if(indeg[i]==0){
                    q.add(i);
                }
            }
        }
        Collections.sort(ans);
        return ans;
    }
}
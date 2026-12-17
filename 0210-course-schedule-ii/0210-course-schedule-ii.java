class Solution {
    public int[] findOrder(int n, int[][] pre) {
        if(pre.length==0){
            int[] an=new int[n];
            for(int i=0;i<n;i++){
                an[i]=i;
            }
            return an;
        }
        ArrayList<ArrayList<Integer>> al=new ArrayList<>();
        for(int i=0;i<n;i++){
            al.add(new ArrayList<>());
        }
        for(int i=0;i<pre.length;i++){
            al.get(pre[i][1]).add(pre[i][0]);
        }
        int indeg[]=new int[n];
        int c=0;
        for(int i=0;i<al.size();i++){
            for(int j=0;j<al.get(i).size();j++){
                indeg[al.get(i).get(j)]++;
            }
        }
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<n;i++){
            if(indeg[i]==0){
                q.add(i);
            }
        }
        ArrayList<Integer> ans=new ArrayList<>();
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
        if(ans.size()!=n){
            return new int[]{};
        }
        int[] an=new int[ans.size()];
        for(int i=0;i<ans.size();i++){
            an[i]=ans.get(i);
        }
        return an;
    }
}
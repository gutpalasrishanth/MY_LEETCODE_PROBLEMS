class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        ArrayList<ArrayList<ArrayList<Integer>>> al=new ArrayList<>();
        for(int i=0;i<=n;i++){
            al.add(new ArrayList<>());
        }
        ArrayList<Integer> dist=new ArrayList<>();
        for(int i=0;i<=n;i++){
            dist.add(Integer.MAX_VALUE);
        }
        dist.set(k,0);
        for(int i=0;i<times.length;i++){
            ArrayList<Integer> a=new ArrayList<>();
            a.add(times[i][2]);
            a.add(times[i][1]);
            al.get(times[i][0]).add(a);
        }
        PriorityQueue<int []> pq=new PriorityQueue<>((a,b)->(a[0]-b[0]));
        pq.add(new int[]{0,k});
        while(!pq.isEmpty()){
            int arr[]=pq.poll();
            int curr_dist=arr[0];
            int curr=arr[1];
            if(curr_dist>dist.get(curr)){continue;}
            for(ArrayList<Integer> aa:al.get(curr)){
                int dest_dist=aa.get(0);
                int dest=aa.get(1);
                if(curr_dist+dest_dist<dist.get(dest)){
                    pq.add(new int[]{curr_dist+dest_dist,dest});
                    dist.set(dest,curr_dist+dest_dist);
                }
            }
        }
        int max=Integer.MIN_VALUE;
        for(int i=1;i<=n;i++){
            if(dist.get(i)>max){
                max=dist.get(i);
            }
        }
        if(max==Integer.MAX_VALUE){
            return -1;
        }
        return max;
    }
}
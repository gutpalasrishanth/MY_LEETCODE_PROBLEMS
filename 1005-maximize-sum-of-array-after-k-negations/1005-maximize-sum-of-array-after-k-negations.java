class Solution {
    public int largestSumAfterKNegations(int[] nums, int k) {
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        for(int i:nums){
            //if(i!=0)
            pq.add(i);
        }
        while(!pq.isEmpty() && k>0){
            int n=pq.poll();
            if(n<=0){
                pq.add(-n);
                k--;
            }else{
                if(k%2!=0){
                    pq.add(-n);
                }else{
                    pq.add(n);
                }
                break;
            }
        }
        int s=0;
        for(int i:pq){
            s+=i;
        }
        return s;
    }
}
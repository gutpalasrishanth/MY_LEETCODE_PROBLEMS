class Solution {
    public int largestSumAfterKNegations(int[] nums, int k) {
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        for(int i:nums){
            pq.add(i);
        }
        while(k>0){
            int n=pq.poll();
            if(n==0){
                pq.add(n);
                break;
            }else if(n<0){
                pq.add(n*(-1));k--;
            }else {
                if(k%2!=0){
                    pq.add(n*(-1));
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
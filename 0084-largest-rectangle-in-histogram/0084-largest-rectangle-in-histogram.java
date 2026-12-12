class Solution {
    public int largestRectangleArea(int[] hts) {
        int[] ns=new int[hts.length];
        int[] ps=new int[hts.length];
        Stack<Integer> s=new Stack<>();
        for(int i=0;i<hts.length;i++){
            while(!s.isEmpty()&&hts[i]<=hts[s.peek()]){
                s.pop();
            }
            if(s.isEmpty()){
                ps[i]=-1;
            }else{
                ps[i]=s.peek();
            }
            s.push(i);
        }
        while(!s.isEmpty()){
            s.pop();
        }
        for(int i=hts.length-1;i>=0;i--){
            while(!s.isEmpty()&& hts[i]<=hts[s.peek()]){
                s.pop();
            }
            if(s.isEmpty()){
                ns[i]=hts.length;
            }else{
                ns[i]=s.peek();
            }
            
            s.push(i);
        }
        
        int max=0;
        for(int i=0;i<hts.length;i++){
            int wid=ns[i]-ps[i]-1;
            max=Math.max(max,hts[i]*wid);
        }
        return max;
    }
}
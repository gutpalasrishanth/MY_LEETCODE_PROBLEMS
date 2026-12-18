class Solution {
    public int largestRectangleArea(int[] hts) {
        int ns[]=new int[hts.length];
        int ps[]=new int[hts.length];
        Stack<Integer> s=new Stack<>();
        for(int i=hts.length-1;i>=0;i--){
            while(!s.isEmpty() && hts[s.peek()]>=hts[i]){
                s.pop();
            }
            if(s.isEmpty()){
                ns[i]=hts.length;
            }else{
                ns[i]=s.peek();
            }
            s.push(i);
        }
        s.clear();
        for(int i=0;i<hts.length;i++){
            while(!s.isEmpty() && hts[s.peek()]>=hts[i]){
                s.pop();
            }
            if(s.isEmpty()){
                ps[i]=-1;
            }else{
                ps[i]=s.peek();
            }
            s.push(i);
        }
        int ans=0;
        for(int i=0;i<hts.length;i++){
            int wid=ns[i]-ps[i]-1;
            int hei=hts[i];
            ans=Math.max(ans,hei*wid);
        }
        return ans;
    }
}
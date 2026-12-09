class Solution {
    public int trap(int[] h) {
        int pref[]=new int[h.length];
        int suff[]=new int[h.length];
        pref[0]=h[0];
        for(int i=1;i<h.length;i++){
            pref[i]=Math.max(h[i],pref[i-1]);
        }
        suff[h.length-1]=h[h.length-1];
        for(int i=h.length-2;i>=0;i--){
            suff[i]=Math.max(h[i],suff[i+1]);
        }
        int ans=0;
        for(int i=0;i<h.length;i++){
            System.out.println(pref[i]+"  "+suff[i]);
            ans=ans+Math.min(suff[i],pref[i])-h[i];
        }
        return ans;
    }
}
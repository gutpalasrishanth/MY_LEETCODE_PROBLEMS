class Solution {
    public int countDays(int days, int[][] m) {
        int ans=0;
        Arrays.sort(m,(a,b)->(a[0]-b[0]));
        ArrayList<ArrayList<Integer>> al=new ArrayList<>();
        for(int i=0;i<m.length;i++){
            if(i==0||al.get(al.size()-1).get(1)<m[i][0]){
                ArrayList<Integer> a=new ArrayList<>();
                a.add(m[i][0]);
                a.add(m[i][1]);
                al.add(a);
            }else{
                al.get(al.size()-1).set(1,Math.max(al.get(al.size()-1).get(1),m[i][1]));
            }
        }
        for(int i=0;i<al.size();i++){
            if(i==0){
                ans+=al.get(i).get(0)-1;
            }else{
                ans+=al.get(i).get(0)-al.get(i-1).get(1)-1;
            }
        }
        if(al.get(al.size()-1).get(1)!=days){
            ans+=days-al.get(al.size()-1).get(1);
        }
        return ans;
    }
}
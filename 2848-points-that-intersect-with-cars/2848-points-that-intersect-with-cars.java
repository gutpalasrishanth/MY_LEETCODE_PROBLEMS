class Solution {
    public int numberOfPoints(List<List<Integer>> ans) {
        ArrayList<ArrayList<Integer>> al=new ArrayList<>();
        Collections.sort(ans,(a,b)->(a.get(0)-b.get(0)));
        for(int i=0;i<ans.size();i++){
            if(i==0 || al.get(al.size()-1).get(1)<ans.get(i).get(0)){
                ArrayList<Integer> aa=new ArrayList<>();
                aa.add(ans.get(i).get(0));
                aa.add(ans.get(i).get(1));
                al.add(aa);
            }else{
                al.get(al.size()-1).set(1,Math.max(ans.get(i).get(1),al.get(al.size()-1).get(1)));
            }
        }
        int res=0;
        for(int i=0;i<al.size();i++){
            res+=al.get(i).get(1)-al.get(i).get(0)+1;
        }
        return res;

    }
}
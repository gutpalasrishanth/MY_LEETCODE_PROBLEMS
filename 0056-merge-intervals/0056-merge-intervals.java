class Solution {
    public int[][] merge(int[][] in) {
        ArrayList<ArrayList<Integer>> al=new ArrayList<>();
        Arrays.sort(in,(a,b)->(a[0]-b[0]));
        ArrayList<Integer> a=new ArrayList<>();
        a.add(in[0][0]);
        a.add(in[0][1]);
        al.add(a);
        for(int i=1;i<in.length;i++){
            if(al.get(al.size()-1).get(1)>=in[i][0]){
                al.get(al.size()-1).set(1, Math.max(in[i][1], al.get(al.size()-1).get(1)));
            }else{
                ArrayList<Integer> ap=new ArrayList<>();
                ap.add(in[i][0]);
                ap.add(in[i][1]);
                al.add(ap);
            }
        }
        int[][] arr=new int[al.size()][2];
        for(int i=0;i<al.size();i++){
            arr[i][0]=al.get(i).get(0);
            arr[i][1]=al.get(i).get(1);
        }
        return arr;
    }
}
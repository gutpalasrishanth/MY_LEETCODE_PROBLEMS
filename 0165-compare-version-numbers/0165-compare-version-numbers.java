class Solution {
    public int compareVersion(String v1, String v2) {
        int i=0;
        int j=0;
        while(i<v1.length()||j<v2.length()){
            int vv1=0;
            int vv2=0;
            while(i<v1.length()&&v1.charAt(i)!='.'){
                vv1=vv1*10+(v1.charAt(i)-'0');
                i++;
            }
            while(j<v2.length()&& v2.charAt(j)!='.'){
                vv2=vv2*10+(v2.charAt(j)-'0');
                j++;
            }
            //System.out.println(vv1+" "+vv2);
            if(vv1<vv2){
                return -1;
            }
            if(vv1>vv2){
                return 1;
            }
            i++;j++;
        }
        return 0;
    }
}
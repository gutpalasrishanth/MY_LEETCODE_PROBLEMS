class Solution {
    public String orderlyQueue(String s, int k) {
        if(k>1){
            char[] arr=s.toCharArray();
            Arrays.sort(arr);
            return new String(arr);
        }
        String min=s;
        String ss=s+s;
        for(int i=0;i<s.length();i++){
            String str=ss.substring(i,i+s.length());
            if(str.compareTo(min)<0){
                min=str;
            }
        }
        return min;
    }
}
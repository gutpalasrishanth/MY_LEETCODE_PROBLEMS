class Solution {
    public int firstMatchingIndex(String s) {
        int i=0;
        int j=s.length()-1;
        while(i<=j){
            char a=s.charAt(i);
            char b=s.charAt(j);
            if(a==b){
                return i;
            }
            i++;j--;
        }
        return -1;
    }
}
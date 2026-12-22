class Solution {
    boolean pal(String str){
        int i=0;
        int j=str.length()-1;
        while(i<j){
            if(str.charAt(i)!=str.charAt(j)){
                return false;
            }
            i++;j--;
        }
        return true;
    }
    public boolean validPalindrome(String s) {
        int i=0;
        int j=s.length()-1;
        while(i<j){
            if(s.charAt(i)!=s.charAt(j)){
                if(pal(s.substring(i+1,j+1)) || pal(s.substring(i,j))){
                    return true;
                }else{
                    return false;
                }
            }
            i++;j--;
        }
        return true;
    }
}
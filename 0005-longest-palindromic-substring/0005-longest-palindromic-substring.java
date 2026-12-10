class Solution {
    boolean isPal(String str){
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
    public String longestPalindrome(String s) {
        int ans=0;
        String aa="";
        for(int i=0;i<s.length();i++){
            for(int j=i;j<s.length();j++){
                String str=s.substring(i,j+1);
                if(isPal(str)){
                    if(ans<str.length()){
                        ans=str.length();
                        aa=str;
                    }
                    //ans=Math.max(ans,str.length());
                }
            }
        }
        return aa;
    }
}
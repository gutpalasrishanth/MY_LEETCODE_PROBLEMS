class Solution {
    public String breakPalindrome(String p) {
        if(p.length()==0||p.length()==1){
            return "";
        }
        int i=0;
        while(i<p.length()&&p.charAt(i)=='a'){
            i++;
        }
        String str;
        if(i==(p.length())/2 || i==p.length()){
            str=p.substring(0,p.length()-1)+'b';
        }else{
            str=p.substring(0,i)+'a'+p.substring(i+1,p.length());
        }
        return str;
    }
}
class Solution {
    public String countAndSay(int n) {
        String str="1";
        while(n!=1){
            int j=0;
            String newStr="";
            while(j<str.length()){
            int c=0;
            char ch=str.charAt(j);
            while(j<str.length() && str.charAt(j)==ch){
                j++;
                c++;
            }
            newStr+=""+c+ch;
            }
            str=newStr;
            n--;
        }
        return str;
    }
}
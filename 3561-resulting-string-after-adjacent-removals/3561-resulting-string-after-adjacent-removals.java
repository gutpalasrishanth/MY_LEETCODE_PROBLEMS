class Solution {
    public String resultingString(String s) {
        StringBuilder str=new StringBuilder(s);
        for(int i=1;i<str.length();i++){
            int a=str.charAt(i-1)-'a';
            int b=str.charAt(i)-'a';
            int diff=Math.abs(a-b);
            if(diff==1 || diff==25){
                str.deleteCharAt(i);
                str.deleteCharAt(i-1);
                i=Math.max(0,i-2);
            }
        }
        return str.toString();
    }
}
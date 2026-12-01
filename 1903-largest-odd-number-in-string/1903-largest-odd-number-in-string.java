class Solution {
    public String largestOddNumber(String num) {
        StringBuilder sb=new StringBuilder(num);
        while(sb.length()>0){
            int n=sb.charAt(sb.length()-1)-'0';
            if(n%2==0){
                sb.deleteCharAt(sb.length()-1);
            }else{
                return sb.toString();
            }
        }
        return sb.toString();
    }
}
class Solution {
    public String makeFancyString(String s) {
        StringBuilder str=new StringBuilder();
        int i=0;
        while(i<s.length()){
            char ch=s.charAt(i);
            int c=1;
            while(i<s.length() && s.charAt(i)==ch){
                if(c<=2){
                    str.append(s.charAt(i));
                }
                c++;
                i++;
            }
        }
        return str.toString();
    }
}
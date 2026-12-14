class Solution {
    public String customSortString(String or, String s) {
        int freq[]=new int[26];
        for(char ch:s.toCharArray()){
            freq[ch-'a']++;
        }
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<or.length();i++){
            int n=freq[or.charAt(i)-'a'];
            char ch=or.charAt(i);
            for(int j=0;j<n;j++){
                sb.append(ch);
            }
            freq[or.charAt(i)-'a']=0;
        }
        for(int i=0;i<s.length();i++){
            if(freq[s.charAt(i)-'a']!=0){
                sb.append(s.charAt(i));
            }
        }
        return sb.toString();
    }
}
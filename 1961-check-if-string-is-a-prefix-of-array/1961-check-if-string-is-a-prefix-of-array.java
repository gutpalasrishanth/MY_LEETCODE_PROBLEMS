class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb=new StringBuilder();
        int i=0;
        while(i<words.length && sb.length()<s.length()){
            sb.append(words[i++]);
            if(sb.toString().equals(s)){
                return true;
            }
            if(!s.startsWith(sb.toString())){
                return false;
            }
        }
        return false;
    }
}
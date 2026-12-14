class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int pf[]=new int[26];
        int cf[]=new int[26];
        if(s1.length()>s2.length()){
            return false;
        }
        for(int i=0;i<s1.length();i++){
            pf[s1.charAt(i)-'a']++;
            cf[s2.charAt(i)-'a']++;
        }
        if(Arrays.equals(pf,cf)){
            return true;
        }
        for(int i=s1.length();i<s2.length();i++){
            cf[s2.charAt(i)-'a']++;
            cf[s2.charAt(i-s1.length())-'a']--;
            if(Arrays.equals(pf,cf)){
                return true;
            }
        }
        return false;
    }
}
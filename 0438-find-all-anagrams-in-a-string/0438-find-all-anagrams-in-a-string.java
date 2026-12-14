class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        int pf[]=new int[26];
        int cf[]=new int[26];
        List<Integer> ans=new ArrayList<>();
        if(p.length()>s.length()){
            return ans;
        }
        for(int i=0;i<p.length();i++){
            pf[p.charAt(i)-'a']++;
            cf[s.charAt(i)-'a']++;
        }
        if(Arrays.equals(pf,cf)){
            ans.add(0);
        }
        for(int i=p.length();i<s.length();i++){
            cf[s.charAt(i)-'a']++;
            cf[s.charAt(i-p.length())-'a']--;
            if(Arrays.equals(pf,cf)){
                ans.add(i-p.length()+1);
            }
        }
        return ans;
    }
}
class Solution {
    public String frequencySort(String s) {
        HashMap<Character,Integer> hm=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            hm.put(ch,hm.getOrDefault(ch,0)+1);
        }
        ArrayList<Character> al=new ArrayList<>(hm.keySet());
        Collections.sort(al,(a,b)->(hm.get(b)-hm.get(a)));
        StringBuilder sb=new StringBuilder();
        for(char ch:al){
            int f=hm.get(ch);
            for(int i=0;i<f;i++){
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}
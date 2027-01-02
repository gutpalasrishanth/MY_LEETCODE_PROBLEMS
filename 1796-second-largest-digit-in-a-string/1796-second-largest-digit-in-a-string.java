class Solution {
    public int secondHighest(String s) {
        int fir=-1;
        int sec=-1;
        for(char ch:s.toCharArray()){
            if(ch>='0'&&ch<='9'){
                if((ch-'0')>fir){
                    sec=fir;
                    fir=ch-'0';
                }else if((ch-'0')>sec && (ch-'0')!=fir){
                    sec=ch-'0';
                }
            }
        }
        return sec;
    }
}
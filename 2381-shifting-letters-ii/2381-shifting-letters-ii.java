class Solution {
    public String shiftingLetters(String str, int[][] s) {
        int arr[]=new int[str.length()];
        for(int i=0;i<s.length;i++){
            if(s[i][2]==0){
                arr[s[i][0]]--;
                if(s[i][1]+1<arr.length)
                arr[s[i][1]+1]++;
            }else{
                arr[s[i][0]]++;
                if(s[i][1]+1<arr.length)
                arr[s[i][1]+1]--;
            }
        }
        StringBuilder st=new StringBuilder();
        for(int i=1;i<arr.length;i++){
            arr[i]+=arr[i-1];
        }
        for(int i=0;i<arr.length;i++){
            int val=str.charAt(i)-'a';
            arr[i]=arr[i]%26;
            if(arr[i]<0){
                arr[i]+=26;
            }
            val=(val+arr[i])%26;
            st.append((char)('a'+val));
        }
        return st.toString();
    }
}
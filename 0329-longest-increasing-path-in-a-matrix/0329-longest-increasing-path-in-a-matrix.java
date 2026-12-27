class Solution {
    int c=0;
    int ans(int[][] mat,int i,int j,int[][] dp){
        if(dp[i][j]!=0) return dp[i][j];
        int max=1;
        if(i+1<mat.length && mat[i][j]<mat[i+1][j]){
            max=Math.max(max,1+ans(mat,i+1,j,dp));
        }
        if(i-1>=0 && mat[i][j]<mat[i-1][j]){
            max=Math.max(max,1+ans(mat,i-1,j,dp));
        }
        if(j+1<mat[0].length && mat[i][j]<mat[i][j+1]){
            max=Math.max(max,1+ans(mat,i,j+1,dp));
        }
        if(j-1>=0 && mat[i][j]<mat[i][j-1]){
            max=Math.max(max,1+ans(mat,i,j-1,dp));
        }
        return dp[i][j]=max;
    }
    public int longestIncreasingPath(int[][] mat) {
        int max=0;
        int dp[][]=new int[mat.length][mat[0].length];
        for(int i=0;i<mat.length;i++){
            for(int j=0;j<mat[0].length;j++){
                max=Math.max(max,ans(mat,i,j,dp));
            }
        }
        return max;
    }
}
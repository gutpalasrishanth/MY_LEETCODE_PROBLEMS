class Solution {
    int dp[][];
    int find(int grid[][],int i,int j){
        if(i==grid.length-1 && j==grid[i].length-1){
            return 1;
        }
        if(i>=grid.length||j>=grid[i].length){
            return 0;
        }
        if(grid[i][j]==1){
            return 0;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        int down=find(grid,i+1,j);
        int right=find(grid,i,j+1);
        return dp[i][j]=down+right;
    }
    public int uniquePathsWithObstacles(int[][] obs) {
        dp=new int[obs.length][obs[0].length];
        for(int arr[]:dp)
        Arrays.fill(arr,-1);
        if(obs[obs.length-1][obs[0].length-1]==1){
            return 0;
        }
        return find(obs,0,0);
    }
}
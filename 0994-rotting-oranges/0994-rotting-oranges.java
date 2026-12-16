class Solution {
    public int orangesRotting(int[][] grid) {
        int c=0;
        int fresh=0;
        Queue<int[]> q=new LinkedList<>();
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==2){
                    q.add(new int[]{i,j});
                }
                if(grid[i][j]==1){
                    fresh++;
                }
            }
        }
        if(fresh==0){
            return 0;
        }
        if(q.isEmpty()){
            return -1;
        }
        while(!q.isEmpty()){
            int len=q.size();
            c++;
            for(int i=0;i<len;i++){
                int arr[]=q.poll();
                int a=arr[0];
                int b=arr[1];
                if(a-1>=0){
                    if(grid[a-1][b]==1){
                        grid[a-1][b]=2;
                        fresh--;
                        q.add(new int[]{a-1,b});
                    }
                }
                 if(a+1<grid.length){
                    if(grid[a+1][b]==1){
                        grid[a+1][b]=2;
                        fresh--;
                        q.add(new int[]{a+1,b});
                    }
                }
                if(b-1>=0){
                    if(grid[a][b-1]==1){
                        grid[a][b-1]=2;
                        fresh--;
                        q.add(new int[]{a,b-1});
                    }
                }
                if(b+1<grid[0].length){
                    if(grid[a][b+1]==1){
                        grid[a][b+1]=2;
                        fresh--;
                        q.add(new int[]{a,b+1});
                    }
                }
            }
        }
        if(fresh>0){
            return -1;
        }
        return c-1;   
    }
}
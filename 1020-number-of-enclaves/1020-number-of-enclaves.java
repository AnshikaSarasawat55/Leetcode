class Solution {
    int[] dr = {-1, 0, 1, 0};
    int[] dc = {0, 1, 0, -1};
    public int numEnclaves(int[][] grid) {
        int[][] visited=new int[grid.length][grid[0].length];
        for(int i=0;i<grid.length;i++){
            for(int j =0;j<grid[0].length;j++){
                if((i == 0||i == grid.length-1|| j ==0 ||j==grid[0].length-1 )&& grid[i][j] == 1&&visited[i][j]==0 ){
                    dfs(i,j,grid,visited);

                }
            }
        }
        int count=0;
       for(int i=0;i<grid.length;i++){
            for(int j =0;j<grid[0].length;j++){
                if(grid[i][j]==1 && visited[i][j]==0){
                    count++;
                }
            }
        }
       return count;
        
    }
    public void dfs(int row , int col, int[][] grid,int[][] visited){
        visited[row][col]=1;
         for (int i = 0; i < 4; i++) {

            int nrow = row + dr[i];
            int ncol = col + dc[i];

            if (nrow >= 0 && nrow < grid.length &&
                ncol >= 0 && ncol < grid[0].length &&
                grid[nrow][ncol] == 1 &&
                visited[nrow][ncol] == 0) {

                dfs(nrow, ncol, grid, visited);
            }
        }
    }
}
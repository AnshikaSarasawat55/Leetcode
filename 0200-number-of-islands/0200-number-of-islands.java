class Solution {
    public int numIslands(char[][] grid) {
        int[][] visited = new int[grid.length][grid[0].length];
        int count = 0;

        for(int i = 0; i < grid.length; i++) {
            for(int j = 0; j < grid[0].length; j++) {

                if(visited[i][j] == 0 && grid[i][j] == '1') {
                    count++;
                    bfs(i, j, grid, visited);
                }
            }
        }
        return count;
    }

    public void bfs(int i, int j, char[][] grid, int[][] visited) {

        Queue<int[]> queue = new LinkedList<>();

        visited[i][j] = 1;
        queue.add(new int[]{i, j});

        int[] dr = {-1, 0, 1, 0};
        int[] dc = {0, 1, 0, -1};

        while(!queue.isEmpty()) {

            int row = queue.peek()[0];
            int col = queue.peek()[1];
            queue.poll();

            for(int k = 0; k < 4; k++) {

                int nrow = row + dr[k];
                int ncol = col + dc[k];

                if(nrow >= 0 && nrow < grid.length
                   && ncol >= 0 && ncol < grid[0].length
                   && grid[nrow][ncol] == '1'
                   && visited[nrow][ncol] == 0) {

                    queue.add(new int[]{nrow, ncol});
                    visited[nrow][ncol] = 1;
                }
            }
        }
    }
}
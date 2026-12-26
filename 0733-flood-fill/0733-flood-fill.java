class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int[][] ans=new int [image.length][image[0].length];
        int[][]visited=new int [image.length][image[0].length];
        int initial = image[sr][sc];
         for(int i = 0; i < image.length; i++) {
            for(int j = 0; j < image[0].length; j++) {
                ans[i][j] = image[i][j];
            }
        }
        bfs(sr,sc,visited,ans,image,color,initial);

        return ans;
        
    }
    public void bfs(int sr, int sc,int[][] visited,int[][] ans,int[][] image,int color,int initial){
        Queue<int[]> q =new LinkedList<>();
        q.add(new int[]{sr,sc});
        visited[sr][sc]=1;
        ans[sr][sc]=color;
       
        int[] dr={-1,0,1,0};
        int[] dc={0,1,0,-1};
        while(!q.isEmpty()){
              int row =q.peek()[0];
              int col=q.peek()[1];
              q.poll();
               
              for(int i =0;i<4;i++){
                int nrow=row + dr[i];
                int ncol= col+dc[i];
                if(nrow >= 0 && nrow <image.length && ncol >=0&& ncol < image[0].length && visited[nrow][ncol] == 0 &&image[nrow][ncol]==initial){
                    q.add(new int[]{nrow,ncol});
                    visited[nrow][ncol]=1;
                    ans[nrow][ncol]= color;
                }
              }
        }
    }

}
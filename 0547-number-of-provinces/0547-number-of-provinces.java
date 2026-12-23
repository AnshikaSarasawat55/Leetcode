class Solution {
    public int findCircleNum(int[][] isConnected) {
        int v = isConnected.length;
        boolean[] visited=new boolean[v];
        int count = 0;

        for(int i = 0; i < v; i++) {

            if(!visited[i]) {
                count++;

                dfs(i, isConnected, visited);
            }
        }
        return count; 
    }
    public void dfs(int node,int[][] isConnected,boolean[] visited){
        visited[node] = true;
        for(int i=0;i<isConnected.length;i++){
            if(isConnected[node][i]==1 && !visited[i] ){
                visited[i] =true;
                dfs(i,isConnected,visited);

            }
        }
    }
}
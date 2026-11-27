class Solution {
    int[][] dirs = {{0,1},{0,-1},{1,0},{-1,0}};
    int INF = Integer.MAX_VALUE;
    public void islandsAndTreasure(int[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        Queue<int[]> q = new LinkedList<>();
        
        for(int i = 0; i < rows; i++){
            for(int j = 0; j < cols; j++){
                if(grid[i][j] == 0){
                    q.offer(new int[]{i,j});
                }
            }
        }

        while(!q.isEmpty()){
            int[] curr = q.poll();
            int r = curr[0], c = curr[1];
            for(int[] d: dirs){
                int nr = r + d[0], nc = c + d[1];
                if(nr >= 0 && nc >= 0 && nr < rows && nc < cols && grid[nr][nc] == INF){
                    grid[nr][nc] = grid[r][c] + 1;
                    q.offer(new int[]{nr,nc});
                }
            }
        }
    }
}

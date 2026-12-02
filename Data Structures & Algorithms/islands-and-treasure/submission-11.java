class Solution {
    int[][] dirs = {{0,1},{1,0},{0,-1},{-1,0}};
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
            for(int[] dir: dirs){
                int nr = r + dir[0], nc = c + dir[1];
                if(nr >= 0 && nr < rows && nc >= 0 && nc < cols && grid[nr][nc] == INF){
                    grid[nr][nc] = 1 + grid[r][c];
                    q.offer(new int[]{nr,nc});
                }
            }
        }
    }
}

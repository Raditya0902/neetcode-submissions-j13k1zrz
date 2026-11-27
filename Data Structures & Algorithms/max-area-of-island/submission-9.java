class Solution {
    int[][] dirs = {{0,1},{0,-1},{-1,0},{1,0}};
    public int maxAreaOfIsland(int[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        int max = 0;
        for(int i = 0; i < rows; i++){
            for(int j = 0; j < cols; j++){
                if(grid[i][j] == 1){
                    max = Math.max(max, dfs(i,j,grid));
                }
            }
        }
        return max;
    }

    int dfs(int i, int j, int[][] grid){
        if(i < 0 || j < 0 || i >= grid.length || j >= grid[0].length || grid[i][j] == 0) return 0;
        int area = 1;
        grid[i][j] = 0;
        for(int[] dir: dirs){
            area += dfs(i + dir[0], j + dir[1], grid);
        }
        return area;
    }
}

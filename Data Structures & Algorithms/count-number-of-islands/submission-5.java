class Solution {
    int[][] dirs = {{-1,0},{0,1},{1,0},{0,-1}};
    public int numIslands(char[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        int islands = 0;

        for(int i = 0; i < rows; i++){
            for(int j = 0; j < cols; j++){
                if(grid[i][j] == '1'){
                    islands++;
                    dfs(i, j, grid);
                }
            }
        }
        return islands;
    }

    void dfs(int i, int j, char[][] grid){
        if(i < 0 || j < 0 || i >= grid.length || j >= grid[0].length || grid[i][j] != '1') return;
        grid[i][j] = '0';
        for(int[] dir: dirs){
            dfs(i + dir[0], j + dir[1], grid);
        }
    }
}

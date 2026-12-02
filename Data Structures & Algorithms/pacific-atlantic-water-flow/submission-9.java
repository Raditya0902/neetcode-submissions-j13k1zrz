class Solution {
    int[][] dirs = {{0,1},{1,0},{-1,0},{0,-1}};
    int rows, cols;
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        rows = heights.length;
        cols = heights[0].length;
        boolean[][] pac = new boolean[rows][cols];
        boolean[][] atl = new boolean[rows][cols];

        for(int i = 0; i < rows; i++){
            dfs(i,0,heights,pac);
            dfs(i,cols-1,heights,atl);
        }

        for(int j = 0; j < cols; j++){
            dfs(0,j,heights,pac);
            dfs(rows-1,j,heights,atl);
        }

        List<List<Integer>> res = new ArrayList<>();
        for(int i = 0; i < rows; i++){
            for(int j = 0; j < cols; j++){
                if(pac[i][j] && atl[i][j]){
                    res.add(Arrays.asList(i,j));
                }
            }
        }
        return res;
    }

    void dfs(int i, int j, int[][] heights, boolean[][] vis){
        if(vis[i][j]) return;
        vis[i][j] = true;
        for(int[] dir: dirs){
            int nr = i + dir[0], nc = j + dir[1];
            if(nr >= 0 && nr < rows && nc >= 0 && nc < cols && !vis[nr][nc] && heights[nr][nc] >= heights[i][j]){
                dfs(nr, nc, heights, vis);
            }
        }
    }
}

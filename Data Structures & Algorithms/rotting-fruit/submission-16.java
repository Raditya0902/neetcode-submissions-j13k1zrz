class Solution {
    int[][] dirs = {{0,1},{1,0},{0,-1},{-1,0}};
    public int orangesRotting(int[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        Queue<int[]> q = new LinkedList<>();
        int fresh = 0, minutes = 0;
        for(int i = 0; i < rows; i++){
            for(int j = 0; j < cols; j++){
                if(grid[i][j] == 1) fresh++;
                else if(grid[i][j] == 2){
                    q.offer(new int[]{i,j});
                }
            }
        }

        if(fresh == 0) return minutes;

        while(!q.isEmpty()){
            int size = q.size();
            boolean rotten = false;
            for(int i = 0; i < size; i++){
                int curr[] = q.poll();
                int r = curr[0], c = curr[1];
                for(int [] dir: dirs){
                    int nr = r + dir[0], nc = c + dir[1];
                    if(nr >= 0 && nr < rows && nc >= 0 && nc < cols && grid[nr][nc] == 1){
                        grid[nr][nc] = 2;
                        fresh--;
                        rotten = true;
                        q.offer(new int[]{nr, nc});
                    }
                }
            }
            if(rotten) minutes++;
        }

        return fresh == 0 ? minutes : -1;
    }
}

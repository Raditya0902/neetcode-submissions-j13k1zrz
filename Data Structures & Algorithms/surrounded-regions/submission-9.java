class Solution {
    int[][] dirs = {{0,1},{1,0},{0,-1},{-1,0}};
    int rows, cols;
    public void solve(char[][] board) {
        rows = board.length; cols = board[0].length;
        for(int i = 0; i < rows; i++){
            if(board[i][0] == 'O') helper(i,0,board);
            if(board[i][cols-1] == 'O') helper(i, cols - 1, board);
        }
        for(int j = 0; j < cols; j++){
            if(board[0][j] == 'O') helper(0,j,board);
            if(board[rows-1][j] == 'O') helper(rows - 1, j, board);
        }

        for(int i = 0; i < rows; i++){
            for(int j = 0; j < cols; j++){
                if(board[i][j] == 'O') board[i][j] = 'X';
                else if(board[i][j] == 'T') board[i][j] = 'O';
            }
        }
    }

    void helper(int i, int j, char[][] board){
        if(i < 0 || i >= rows || j < 0 || j >= cols || board[i][j] != 'O') return;
        board[i][j] = 'T';
        for(int[] dir: dirs){
            int nr = i + dir[0], nc = j + dir[1];
            helper(nr, nc, board);
        }
    }
}

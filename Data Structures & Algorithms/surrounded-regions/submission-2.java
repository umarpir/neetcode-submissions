class Solution {
    char[][] board;
    int rowMax;
    int colMax;
    
    public char[][] solve(char[][] board) {
        this.board = board;

        this.rowMax = board.length;
        this.colMax = board[0].length;

        for(int row = 0; row < rowMax; row++){
            int leftSide = 0;
            int rightSide = colMax - 1;

            if(board[row][leftSide] == 'O'){
                dfs(row,leftSide);
            }
            if(board[row][rightSide] == 'O'){
                dfs(row,rightSide);
            }
        }

        for(int col = 0; col < colMax; col++){
            int top = 0;
            int bottom = rowMax - 1;

            if(board[top][col] == 'O'){
                dfs(top,col);
            }
            if(board[bottom][col] == 'O'){
                dfs(bottom,col);
            }
        }

        for(int row = 0; row < rowMax; row++){
            for(int col = 0; col < colMax; col++){
                if(board[row][col] == 'S'){
                    board[row][col] = 'O';
                } else if (board[row][col] == 'O'){
                    board[row][col] = 'X';
                }
            }
        }

        return board;
    }

    void dfs(int row, int col){
        if(row > rowMax - 1 || col > colMax - 1 || row < 0 || col < 0){
            return;
        }

        char current = board[row][col];

        if(current == 'X' || current == 'S'){
            return;
        }

        if(current == 'O'){
            board[row][col] = 'S';
        }

        dfs(row + 1 , col);
        dfs(row - 1 , col);
        dfs(row , col + 1);
        dfs(row , col - 1);

    }
}

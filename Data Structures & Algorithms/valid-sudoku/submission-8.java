class Solution {
    // time: O(1)
    // space: O(1)
    public boolean isValidSudoku(char[][] board) {
        boolean[][] rows = new boolean[9][9];
        boolean[][] cols = new boolean[9][9];
        boolean[][] squres = new boolean[9][9];
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (board[r][c] == '.') {
                    continue;
                }
                int val = board[r][c] - '1';
                int squareInd = (r / 3) * 3 + c / 3;
                if (rows[r][val] || cols[c][val] || squres[squareInd][val]) {
                    return false;
                }
                rows[r][val] = true;
                cols[c][val] = true;
                squres[squareInd][val] = true;
            }
        }
        return true;
    }
}

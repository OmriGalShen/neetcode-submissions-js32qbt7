class Solution {
    // time: O(1)
    // space: O(1)
    public boolean isValidSudoku(char[][] board) {
        int[] rows = new int[9];
        int[] cols = new int[9];
        int[] squres = new int[9];
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (board[r][c] == '.') {
                    continue;
                }
                int val = board[r][c] - '1';
                int squareInd = (r / 3) * 3 + c / 3;
                if (((rows[r] & 1 << val) > 0) || ((cols[c] & 1 << val) > 0)
                    || ((squres[squareInd] & 1 << val) > 0)) {
                    return false;
                }
                rows[r] |= 1 << val;
                cols[c] |= 1 << val;
                squres[squareInd] |= 1 << val;
            }
        }
        return true;
    }
}

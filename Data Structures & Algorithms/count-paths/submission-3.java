class Solution {
    /*
    M - m, N - n

    dp[i][j] = number of possible unique paths that can be taken from the top-left corner of the
    grid to grid[i][j]

    dp[i][j] = dp[i-1][j] + dp[i][j-1]

    base cases:
    dp[0][0 <= j < n] = 1
    dp[0 <= i < m][0] = 1

    result:
    dp[m-1][n-1]

    time: O(N*M)
    space: O(N)
    */
    public int uniquePaths(int m, int n) {
        int[] prevRow = new int[n];
        int[] currRow = new int[n];

        for (int i = 0; i < n; i++) {
            prevRow[i] = 1;
            currRow[i] = 1;
        }
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                currRow[j] = prevRow[j] + currRow[j - 1];
            }
            int[] temp = prevRow;
            prevRow = currRow;
            currRow = temp;
        }
        return prevRow[n - 1];
    }
}

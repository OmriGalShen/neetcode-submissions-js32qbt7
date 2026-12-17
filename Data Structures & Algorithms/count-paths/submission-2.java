class Solution {
    /*
    M - m, N - n

    dp[i][j] = number of possible unique paths that can be taken from the top-left corner of the
    grid to grid[i][j]

    dp[i][j] = dp[i-1][j] + dp[i][j-1]

    base cases:
    dp[0][0 <= j < n] = j
    dp[0 <= i < m][0] = i

    result:
    dp[m-1][n-1]


    time: O(N*M)
    space: O(N*M)
    */
    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m][n];
        dp[0][0] = 1;
        for (int i = 1; i < m; i++) {
            dp[i][0] = 1;
        }
        for (int j = 1; j < n; j++) {
            dp[0][j] = 1;
        }
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
            }
        }
        return dp[m - 1][n - 1];
    }
}

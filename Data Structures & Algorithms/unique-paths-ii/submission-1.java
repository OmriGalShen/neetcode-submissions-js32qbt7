class Solution {
    /*
    N - obstacleGrid.length, M - obstacleGrid[0].length

    dp[i][j] = Return the number of possible unique paths that the robot can take to reach the
    obstacleGrid[i][j]

    dp[i][j] = dp[i-1][j] if obstacleGrid[i-1][j] != 1 else 0 + dp[i][j-1] if obstacleGrid[i][j-1]
    != 1 else 0

    base cases
    dp[0][0] = 1
    dp[0][0 <= j < M] = 1 until first 1 then only zeros
    dp[0 <= i < N][0] = 1 until first 1 then only zeros

    result
    dp[n][m]

    time: O(N*M)
    space: O(N*M)
    */
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int n = obstacleGrid.length;
        int m = obstacleGrid[0].length;
        if (obstacleGrid[0][0] == 1 || obstacleGrid[n - 1][m - 1] == 1) {
            return 0;
        }
        int[][] dp = new int[n][m];
        for (int i = 0; i < n && obstacleGrid[i][0] != 1; i++) {
            dp[i][0] = 1;
        }
        for (int j = 0; j < m && obstacleGrid[0][j] != 1; j++) {
            dp[0][j] = 1;
        }
        dp[0][0] = 1;
        for (int i = 1; i < n; i++) {
            for (int j = 1; j < m; j++) {
                if(obstacleGrid[i][j] == 1){
                    continue;
                }
                int count = 0;
                if (obstacleGrid[i - 1][j] == 0) {
                    count += dp[i - 1][j];
                }
                if (obstacleGrid[i][j - 1] == 0) {
                    count += dp[i][j - 1];
                }
                dp[i][j] = count;
            }
        }
        return dp[n-1][m-1];
    }
}
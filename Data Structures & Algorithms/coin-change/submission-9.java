class Solution {
    /*
    N - coins.length, T - amount

    dp[i][j] - min number of coins from coins[0,..,i-1] with sum of j
    0 <= i <= N
    0 <= j <= T

    transition:
    dp[i][j] =
    val = MAX
    for every coin i (1 <= i <= N):
        val = min(val, dp[i-1][j - coins[i-1]]) if j - coins[i-1] >= 0
    find 1 + val if val < MAX

    base case:
    dp[0 <= i <= N][0] = 0
    all other with MAX

    time: O(N*T)
    space: O(N*T)
    */
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int MAX_VAL = amount + 1;
        int[][] dp = new int[n + 1][amount + 1];
        for (int i = 0; i <= n; i++) {
            Arrays.fill(dp[i], MAX_VAL);
            dp[i][0] = 0;
        }
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= amount; j++) {
                int skip = dp[i - 1][j];
                int take = MAX_VAL;
                if (j - coins[i - 1] >= 0) {
                    take = 1 + dp[i][j - coins[i - 1]];
                }
                dp[i][j] = Math.min(skip, take);
            }
        }

        return (dp[n][amount] == MAX_VAL) ? -1 : dp[n][amount];
    }
}

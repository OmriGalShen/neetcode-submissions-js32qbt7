class Solution {
    /*
    def
    N - coins.length
    T - amount

    state
    dp[i][j] = min number of coins from coins[0,..,i-1] equal T
    0 <= i <= N
    0 <= j <= T

    transtion
    dp[i][j] = 
    skip - dp[i-1][j]
    take - 1 + dp[i][j-coins[i-1]] (if j-coins[i-1] >= 0)

    base cases
    dp[0 <= i <= N][0] = 0
    else: max

    result
    dp[N][T]

    time: O(N*T)
    space: O(N*T)
    */
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int max = amount+1;
        int[][] dp = new int[n+1][amount+1];
        for(int i = 0;i<=n;i++){
            Arrays.fill(dp[i], max);
            dp[i][0] = 0;
        }
        for(int i=1;i<=n;i++){
            for(int j=1;j<=amount;j++){
                dp[i][j] = dp[i-1][j];
                if(j-coins[i-1] >= 0){
                    dp[i][j] = Math.min(dp[i][j], 1 + dp[i][j-coins[i-1]]);
                }
            }
        }

        return (dp[n][amount] == max)? -1 : dp[n][amount];
    }
}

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
        int[] dp = new int[amount+1];
        Arrays.fill(dp, max);
        dp[0] = 0;

        for(int i=1;i<=n;i++){
            for(int j=1;j<=amount;j++){
                dp[j] = dp[j];
                if(j-coins[i-1] >= 0){
                    dp[j] = Math.min(dp[j], 1 + dp[j-coins[i-1]]);
                }
            }
        }

        return (dp[amount] == max)? -1 : dp[amount];
    }
}

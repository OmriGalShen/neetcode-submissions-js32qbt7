class Solution {
    /*
    N - coins.length, T - amount

    state:
    dp[i][j] = number of distinct combinations from coins[0,..,i-1] that total to j
    0 <= i <= N
    0 <= j <= T

    transition:
    dp[i][j] = 
    skip - dp[i-1][j]
    take - dp[i][j-coins[i-1]]
    = skip + take

    base cases:
    dp[0 <= i <= N][0] = 1 

    result:
    dp[N][T]

    time: O(N*T)
    space: O(T)
    */
    public int change(int amount, int[] coins) {
        int n = coins.length;
        int[] dp = new int[amount+1];
        dp[0] = 1;

        for(int i=1;i<=n;i++){
            for(int j=0;j<=amount;j++){
                int skip = dp[j];
                int take = (j-coins[i-1] >= 0)? dp[j-coins[i-1]] : 0;
                dp[j] = skip + take;
            }
        }
        return dp[amount];
    }
}

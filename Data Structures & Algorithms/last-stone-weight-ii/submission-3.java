class Solution {
    /*
    N - stones.length, S - sum(stones)
    target = S/2

    dp[i][j] = max weight sum possbile from stones[0,,.,i-1] where weight sum <= j
    0 <= i <= N
    0 <= j <= S/2

    recusrive:
    dp[i][j] -
    1. skip - dp[i-1][j]
    2. take - stones[i-1] + dp[i-1][j-stones[i-1]] if j-stones[i-1] >= 0 else 0
    = Math.max(skip, take)

    base cases:

    result:
    S - dp[N][S/2]

    time: O(N*S)
    space: O(N*S)
    */
    public int lastStoneWeightII(int[] stones) {
        if (stones == null || stones.length == 0) {
            return 0;
        }
        int n = stones.length;
        int sum = 0;
        for (int stone : stones) {
            sum += stone;
        }
        int target = sum / 2;
        int[][] dp = new int[n + 1][target + 1];

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= target; j++) {
                int skip = dp[i - 1][j];
                int take = 0;
                if (j - stones[i - 1] >= 0) {
                    take = stones[i - 1] + dp[i - 1][j - stones[i - 1]];
                }
                dp[i][j] = Math.max(skip, take);
            }
        }
        int p1 = dp[n][target];
        int p2 = sum - dp[n][target];
        return p2 - p1;
    }
}
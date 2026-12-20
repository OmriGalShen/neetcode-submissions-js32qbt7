class Solution {
    /*
    N - cost.length

    state:
    dp[i] - minimum cost to floor i

    transition:
    dp[i] = min(dp[i-1] + cost[i-1], dp[i-2] + cost[i-2])

    base cases:
    dp[0] = 0
    dp[1] = 0

    result:
    dp[N]

    time: O(N)
    space: O(N)

    [1 2 3]
    [0 0 1 0]
    */
    public int minCostClimbingStairs(int[] cost) {
        if(cost == null || cost.length < 2){
            return 0;
        }
        int n = cost.length;
        int[] dp = new int[n+1];
        int prev2 = 0;
        int prev1 = 0;
        for(int i=2;i<=n;i++){
            int curr = Math.min(prev1 + cost[i-1], prev2+cost[i-2]);
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }
}

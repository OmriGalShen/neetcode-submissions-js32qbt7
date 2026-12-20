class Solution {
    /*
    N - nums.length

    state:
    dp[i] - maximum amount of money you can rob from nums[0,..,i-1]
    0 <= i <= N

    transition:
    dp[i] - max(dp[i-2] + nums[i-1], dp[i-1])

    base cases:
    dp[0] = 0
    dp[1] = nums[0]

    result:
    dp[N]

    time: O(N)
    space: O(N)
    */
    public int rob(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n+1];
        int prev2 = 0;
        int prev1 = nums[0];
        for(int i=2;i<=n;i++){
            int curr = Math.max(prev2+nums[i-1], prev1);
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }
}

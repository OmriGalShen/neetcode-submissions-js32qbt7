class Solution {
    /*
    N  - nums.length

    dp[i] = max profit from num[0,..,i-1]

    recursive form:
    dp[i] = max(nums[i-1] + dp[i-2], dp[i-1])

    base cases:
    dp[0] = 0
    dp[1] = nums[0]

    result:
    dp[n]

    time: O(N)
    space: O(1)
    */
    public int rob(int[] nums) {
        if(nums.length == 0){
            return 0;
        }
        int n = nums.length;

        int prev2 = 0;
        int prev1 = nums[0];

        for (int i = 2; i <= n; i++) {
            int curr = Math.max(nums[i-1] + prev2, prev1);
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }
}

class Solution {
    /*
    N - nums.length

    state:
    dp[i] = maximum amount of money from nums[0,..,i-1]
    0 <= i <= N

    transition:
    dp[i] = max(dp[i-2] + nums[i-1], dp[i-1])

    base cases:
    dp[0] = 0
    dp[1] =

    result:

    time:
    space:
    */
    public int rob(int[] nums) {
        if(nums.length == 1){
            return nums[0];
        }
        int n = nums.length;
        return Math.max(maxRob(nums, 0, n-2), maxRob(nums, 1, n-1));
    }

    public int maxRob(int[] nums, int start, int end){
        int prev2 = 0;
        int prev1 = 0;

        for (int i = start; i <= end; i++) {
            int curr = Math.max(prev2 + nums[i], prev1);
            prev2 = prev1;
            prev1 = curr;
        }

        return prev1;
    }
}

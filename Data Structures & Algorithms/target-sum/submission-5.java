class Solution {
    /* N - nums.length, T - Target

    dp[i][j] = number of different ways to sum from nums[0,..,i-1] such that the total sum equals j
    0 <= i <= N
    0 <= j <= 2T

    dp[i][j] = 
    skip = dp[i-1][j + T]
    take + = dp[i-1][j - nums[i-1] + T] (if j - nums[i-1] + T >= 0 else 0)
    take - = dp[i-1][j + nums[i-1] + T] (if j + nums[i-1] + T <= 2T else 0)

    base cases:
    dp[0][0] = 1

    result:
    dp[N][2T]

    time:
    space:
    */
    public int findTargetSumWays(int[] nums, int target) {
        if(nums == null || nums.length == 0){
            return 0;
        }
        int n = nums.length;
        int totalSum = 0;
        for(int num:nums){
            totalSum += num;
        }

        if(Math.abs(target) > totalSum){
            return 0;
        }
        
        int width = 2*totalSum+1;
        int[][] dp = new int[n+1][width];
        dp[0][totalSum] = 1;

        for(int i=1;i<=n;i++){
            for(int j=0;j<width;j++){
                int ways = 0;
                if(j - nums[i-1] >= 0){
                    ways += dp[i-1][j - nums[i-1]];
                }
                if(j + nums[i-1] < width){
                    ways += dp[i-1][j + nums[i-1]];
                }
                dp[i][j] = ways;
            }
        }
        return dp[n][target+totalSum];
    }
}

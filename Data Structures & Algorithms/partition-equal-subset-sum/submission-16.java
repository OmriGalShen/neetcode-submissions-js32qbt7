class Solution {
    /*
    N - nums.length, S = sum(nums)

    dp[i][j] = is there a subset in nums[0,..,i-1] with sum of j

    dp[i][j] =
    skip - dp[i-1][j]
    take - dp[i-1][j - nums[i-1]] if j - nums[i] >= 0

    base cases
    dp[0][0] = true

    result
    dp[N][S/2] 

    time: O(N*S)
    space: O(N*S)
    */
    public boolean canPartition(int[] nums) {
        int n = nums.length;
        int sum = 0;
        for(int num:nums){
            sum += num;
        }
        if(sum %2 != 0){
            return false;
        }
        int target = sum /2;
        boolean[][] dp = new boolean[n+1][target+1];

        for(int i=0;i<=n;i++){
            dp[i][0] = true;
        }

        for(int i=1;i<=n;i++){
            for(int j=1;j<=target;j++){
                boolean skip = dp[i-1][j];
                boolean take = (j - nums[i-1] >= 0) && dp[i-1][j - nums[i-1]];
                dp[i][j] = skip || take;
            }
        }

        return dp[n][target];
    }
}

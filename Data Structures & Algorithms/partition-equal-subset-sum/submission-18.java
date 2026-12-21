class Solution {
    /*
    def:
    N - nums.length, S = sum(nums)

    state:
    dp[i][j] = does num[0,,..i-1] has subset with sum of j
    0 <= i <= N
    0 <= J <= S/2 

    transition:
    dp[i][j] = 
    skip - dp[i-1][j]
    take - dp[i-1][j-nus[i-1]] if j-nus[i-1] >= 0
    = skip || take

    base cases:
    dp[0 <= i <= N][0] = true 

    result:
    dp[N][S/2]

    time: O(N*T)
    space: O(T)
    */
    public boolean canPartition(int[] nums) {
        int n = nums.length;
        int sum = 0;
        for(int num:nums){
            sum += num;
        }
        if(sum % 2 != 0){
            return false;
        }
        int target = sum / 2;
        boolean[] dp = new boolean[target+1];
        dp[0] = true;

        for(int i=1;i<=n;i++){
            for(int j=target;j>=1;j--){
                boolean skip = dp[j];
                boolean take = j-nums[i-1] >= 0 && dp[j-nums[i-1]];
                dp[j] = skip || take;
            }
        }
        return dp[target];
    }
}

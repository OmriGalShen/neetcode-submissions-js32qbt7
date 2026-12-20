class Solution {
    /*
    N - nums.length

    dp[i] -  length of the longest strictly increasing subsequence in nums[0,..,i-1] ending in nums[i-1]
    0 <= i <= N

    transition:
    dp[i] - 
    take - 1 + max(dp[j]) for 0 <= j < i where nums[j-1] < nums[i-1]

    base cases
    dp[0] = 0

    result
    max(dp[i]) for 0 <= i <= N

    time: O(N^2)
    space: O(N)
    */
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n+1];

        for(int i=1;i<=n;i++){
            int maxLen = 0;
            for(int j=1;j<i;j++){
                if(nums[i-1] > nums[j-1]){
                    maxLen = Math.max(maxLen, dp[j]);
                }
            }
            dp[i] = maxLen + 1;
        }

        int maxLen = 0;
        for(int len:dp){
            maxLen = Math.max(maxLen, len);
        }
        return maxLen;
    }
}

class Solution {
    /*
    def
    N - nums.length

    state
    dp[i] =  length of the longest strictly increasing subsequence of s[0,..,i-1] ending in i

    transtion:
    dp[i] = 
    for j between i-1 to 1 find first where number is smaller then nums[j-1] + 1
    else:
    1

    base cases:
    dp[0] = 0
    dp[i != 0] = 1

    result:
    max(dp)

    time: O(N^2)
    space: O(N)
    */
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n+1];
        Arrays.fill(dp, 1);
        dp[0] = 0;
        for(int i=1;i<=n;i++){
            int max = 0;
            for(int j=i-1;j>=1;j--){
                if(nums[j-1] < nums[i-1]){
                    max = Math.max(max,dp[j]);
                }
            } 
            dp[i] = max + 1;
        }
        int max = 0;
        for(int num:dp){
            max = Math.max(max, num);
        }
        return max;
    }
}

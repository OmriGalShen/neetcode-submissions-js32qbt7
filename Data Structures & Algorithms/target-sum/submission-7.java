class Solution {
    /* N - nums.length, T - Target, S - sum(nums), W - 2*S+1

    dp[i][j] = number of different ways to sum from nums[0,..,i-1] such that the total sum equals (j-S)
    0 <= i <= N
    0 <= j < W

    dp[i][j] = 
    take + = dp[i-1][j - nums[i-1]] (if j - nums[i-1] >= 0 else 0)
    take - = dp[i-1][j + nums[i-1]] (if j + nums[i-1] < W  else 0)

    base cases:
    dp[0][S] = 1

    result:
    dp[N][S + target]

    time: O(N*W)
    space: O(W)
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
        int[] prevRow = new int[width];
        int[] currRow = new int[width];
        prevRow[totalSum] = 1;
        currRow[totalSum] = 1;

        for(int i=1;i<=n;i++){
            for(int j=0;j<width;j++){
                int ways = 0;
                if(j - nums[i-1] >= 0){
                    ways += prevRow[j - nums[i-1]];
                }
                if(j + nums[i-1] < width){
                    ways += prevRow[j + nums[i-1]];
                }
                currRow[j] = ways;
            }
            int[] temp = prevRow;
            prevRow = currRow;
            currRow = temp;
        }
        return prevRow[target+totalSum];
    }
}

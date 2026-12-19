class Solution {
    /*
    N - nums.length, S = sum(nums)

    dp[i][j] = is there a subset in nums[0,..,i-1] with sum of j

    dp[i][j] =
    skip - dp[i-1][j]
    take - dp[i-1][j - nums[i-1]] if j - nums[i-1] >= 0

    base cases
    dp[0][0] = true

    result
    dp[N][S/2] 

    time: O(N*S)
    space: O(N*S)
    */
    public boolean canPartition(int[] nums) {
        if(nums == null || nums.length < 2){
            return false;
        }
        int n = nums.length;
        int sum = 0;
        for(int num:nums){
            sum += num;
        }
        if(sum %2 != 0){
            return false;
        }
        int target = sum /2;
        boolean[] prevRow = new boolean[target+1];
        boolean[] currRow = new boolean[target+1];
        prevRow[0] = true;
        currRow[0] = true;

        for(int i=1;i<=n;i++){
            for(int j=1;j<=target;j++){
                boolean skip = prevRow[j];
                boolean take = (j - nums[i-1] >= 0) && prevRow[j - nums[i-1]];
                currRow[j] = skip || take;
            }
            boolean[] temp = prevRow;
            prevRow = currRow;
            currRow = temp;
        }

        return prevRow[target];
    }
}

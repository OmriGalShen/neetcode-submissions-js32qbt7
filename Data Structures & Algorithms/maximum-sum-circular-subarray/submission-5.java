class Solution {
    // time: O(N)
    // space: O(1)
    public int maxSubarraySumCircular(int[] nums) {
        int maxSum = nums[0];
        int minSum = nums[0];
        int currMinSum = 0;
        int currMaxSum = 0;
        int total = 0;
        for(int num:nums){
            total += num;
            currMaxSum = Math.max(0, currMaxSum) + num;
            currMinSum = Math.min(0, currMinSum) + num;
            maxSum = Math.max(maxSum, currMaxSum);
            minSum = Math.min(minSum, currMinSum);
        }
        if(minSum == total){
            return maxSum;
        } else{
            return Math.max(maxSum, total - minSum);
        }
    }
}
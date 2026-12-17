class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int total = 0;
        for (int num : nums) {
            total += num;
        }
        int minSum = nums[0];
        int maxSum = nums[0];
        int currMinSum = 0;
        int currMaxSum = 0;
        for (int num : nums) {
            currMinSum = Math.min(0, currMinSum);
            currMinSum += num;
            minSum = Math.min(minSum, currMinSum);

            currMaxSum = Math.max(0, currMaxSum);
            currMaxSum += num;
            maxSum = Math.max(maxSum, currMaxSum);
        }
        int outer = (minSum == total) ? total : (total - minSum);
        int inner = maxSum;
        return Math.max(outer, inner);
    }
}
class Solution {
    // time: O(N*Log(N))
    // space: O(N)
    public int minSubArrayLen(int target, int[] nums) {
        int minLen = Integer.MAX_VALUE;
        int n = nums.length;
        int[] prefixSum = new int[n];
        int sum = 0;
        for (int i = 0; i < n; i++) {
            prefixSum[i] = sum + nums[i];
            sum += nums[i];
        }
        for (int i = 0; i < n; i++) {
            int l = i, r = n-1;
            while (l < r) {
                int m = l + (r - l) / 2;
                int currSum = (i == 0)? prefixSum[m] : (prefixSum[m] - prefixSum[i-1]);
                if (currSum >= target) {
                    r = m;
                } else {
                    l = m + 1;
                }
            }
            int currSum = (i == 0)? prefixSum[r] : (prefixSum[r] - prefixSum[i-1]);
            if (currSum >= target) {
                minLen = Math.min(minLen, r - i+1);
            }
        }
        return (minLen == Integer.MAX_VALUE) ? 0 : minLen;
    }
}
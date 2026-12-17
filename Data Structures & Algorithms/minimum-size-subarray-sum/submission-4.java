class Solution {
    // time: O(N*Log(N))
    // space: O(N)
    public int minSubArrayLen(int target, int[] nums) {
        int minLen = Integer.MAX_VALUE;
        int n = nums.length;
        int[] prefixSum = new int[n+1];
        for (int i = 0; i < n; i++) {
            prefixSum[i+1] = nums[i] + prefixSum[i];
        }
        for (int i = 0; i < n; i++) {
            int l = i, r = n;
            while (l < r) {
                int m = l + (r - l) / 2;
                if (prefixSum[m] - prefixSum[i] >= target) {
                    r = m;
                } else {
                    l = m + 1;
                }
            }
            if (prefixSum[l] - prefixSum[i] >= target) {
                minLen = Math.min(minLen, l - i);
            }
        }
        return (minLen == Integer.MAX_VALUE) ? 0 : minLen;
    }
}
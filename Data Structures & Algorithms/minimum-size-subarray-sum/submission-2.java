class Solution {
    // time: O(N)
    // space: O(1)
    public int minSubArrayLen(int target, int[] nums) {
        int l = 0;
        int minLen = Integer.MAX_VALUE;
        int sum = 0;
        for(int r=0;r<nums.length;r++){
            sum += nums[r];
            while(l <= r && sum >= target){
                minLen = Math.min(minLen, r-l+1);
                sum -= nums[l];
                l++;
            }       
        }
        return (minLen == Integer.MAX_VALUE)? 0 : minLen;
    }
}
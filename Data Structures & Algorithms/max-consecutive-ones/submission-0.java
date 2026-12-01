class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int result = 0;
        int curr = 0;
        for (int num : nums) {
            if (num == 1) {
                curr ++;
                result = Math.max(result, curr);
            } else {
                curr = 0;
            }
        }
        return result;
    }
}
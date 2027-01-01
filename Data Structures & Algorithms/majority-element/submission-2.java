class Solution {
    // time: O(N)
    // space: O(1)
    public int majorityElement(int[] nums) {
        int currVal = 0;
        int count = 0;
        for (int num : nums) {
            if (count == 0) {
                currVal = num;
            }
            if (num == currVal) {
                count++;
            } else {
                count--;
            }
        }
        return currVal;
    }
}
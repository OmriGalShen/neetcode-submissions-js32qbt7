class Solution {
    // time: O(N)
    // space: O(1)
    public int findDuplicate(int[] nums) {
        int slow = 0, fast = 0;
        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while(slow != fast);

        int curr = 0;
        do {
            curr = nums[curr];
            slow = nums[slow];
        } while (curr != slow);

        return curr;
    }
}

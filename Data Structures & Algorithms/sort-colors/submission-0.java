class Solution {
    // time: O(N)
    // space: O(1)
    public void sortColors(int[] nums) {
        int l = 0, r = nums.length - 1, m = 0;
        while (m <= r) {
            if (nums[m] == 1) {
                m++;
                continue;
            } else if (nums[m] == 2) {
                swap(nums, m, r);
                r--;
            } else {
                swap(nums, l, m);
                l++;
                m++;
            }
        }
    }

    private void swap(int[] nums, int l, int r) {
        int temp = nums[l];
        nums[l] = nums[r];
        nums[r] = temp;
    }
}
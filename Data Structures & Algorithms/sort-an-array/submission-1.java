class Solution {
    // time: O(N*log(N))
    // space: O(N)
    public int[] sortArray(int[] nums) {
        int[] temp = new int[nums.length];
        mergeSort(nums, temp, 0, nums.length - 1);
        return nums;
    }

    private void mergeSort(int[] nums, int[] temp, int l, int r) {
        if (r <= l) {
            return;
        }
        int m = l + (r - l) / 2;
        mergeSort(nums, temp, l, m);
        mergeSort(nums, temp, m + 1, r);
        merge(nums, temp, l, m, r);
    }

    private void merge(int[] nums, int[] temp, int l, int m, int r) {
        int i = l;
        int j = m + 1;
        int k = l;
        while (i <= m && j <= r) {
            if (nums[i] <= nums[j]) {
                temp[k] = nums[i];
                i++;
            } else {
                temp[k] = nums[j];
                j++;
            }
            k++;
        }
        while (i <= m) {
            temp[k] = nums[i];
            i++;
            k++;
        }
        while (j <= r) {
            temp[k] = nums[j];
            j++;
            k++;
        }
        for (i = l; i <= r; i++) {
            nums[i] = temp[i];
        }
    }
}
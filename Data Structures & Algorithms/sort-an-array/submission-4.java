class Solution {
    private Random rand = new Random();

    // time: avg O(N*log(N)), worst O(N^2)
    // space: avg O(log(N)), worst O(N)
    public int[] sortArray(int[] nums) {
        int n = nums.length;
        quicksort(nums, 0, nums.length-1);
        return nums;
    }

    private void quicksort(int[] nums, int l, int r){
        if(r <= l){
            return;
        }
        int pivot = partition(nums, l, r);
        quicksort(nums, l, pivot-1);
        quicksort(nums, pivot+1, r);
    }

    private int partition(int[] nums, int l, int r){
        int pivot = l + rand.nextInt(r-l+1);
        swap(nums, pivot, r);
        int i = l;
        for(int j=l;j<r;j++){
            if(nums[j] <= nums[r]){
                swap(nums, i, j);
                i++;
            }
        }
        swap(nums, i, r);
        return i;
    }

    private void swap(int[] nums, int l, int r){
        int temp = nums[l];
        nums[l] = nums[r];
        nums[r] = temp;
    }
}
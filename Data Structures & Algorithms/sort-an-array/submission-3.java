class Solution {

    // time: O(N*log(N))
    // space: O(1)
    public int[] sortArray(int[] nums) {
        int n = nums.length;

        // build maxHeap
        for(int i=n/2-1; i >= 0;i--){
            heapify(nums, i, n);
        }

        // extract max one by one
        for(int i=n-1;i>0;i--){
            swap(nums, 0, i);
            heapify(nums, 0, i);
        }
        return nums;
    }

    private void heapify(int[] nums, int i, int size){
        while(i < size){
            int largest = i;
            int left = 2*i+1;
            int right = 2*i+2;
            if(left < size && nums[left] > nums[largest]){
                largest = left;
            }
            if(right < size && nums[right] > nums[largest]){
                largest = right;
            }
            if(largest == i){
                break;
            }
            swap(nums, i, largest);
            i = largest;
        }
    }

    private void swap(int[] nums, int i, int j){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
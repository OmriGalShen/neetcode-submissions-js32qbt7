class Solution {
    // time: O(N)
    // space: O(1)
    public int removeDuplicates(int[] nums) {
        int l=1;
        boolean flag = false;
        for(int r=1;r<nums.length;r++){
            if(nums[r] == nums[r-1] && !flag){
                nums[l] = nums[r];
                l++;
                flag = true;
            } else if(nums[r] != nums[r-1]){
                nums[l] = nums[r];
                l++;
                flag = false;
            }
        }
        return l;
    }
}
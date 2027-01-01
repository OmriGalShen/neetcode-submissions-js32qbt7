class Solution {
    // time: O(N)
    // space: O(1)
    public int majorityElement(int[] nums) {
        int currVal = nums[0];
        int currCount = 1;
        for(int i=1;i<nums.length;i++){
            if(nums[i] == currVal){
                currCount++;
            } else if(currCount == 1){
                currVal = nums[i];
            } else{
                currCount--;
            }
        }
        return currVal;
    }
}
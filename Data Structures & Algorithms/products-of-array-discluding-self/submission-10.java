class Solution {
    // time: O(N)
    // space: output O(N), aux O(1)
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        int leftPrefix = 1;
        for(int i=0;i<n;i++){
            result[i] = leftPrefix;
            leftPrefix *= nums[i];
        }
        int rightPrefix = 1;
        for(int i=n-1;i>=0;i--){
            result[i] *= rightPrefix;
            rightPrefix *= nums[i];
        }
        return result;
    }
}  

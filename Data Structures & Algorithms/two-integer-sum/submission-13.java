class Solution {
    // time: O(N)
    // space: O(N)
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> valToInd = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int diff = target - nums[i];
            Integer targetIndex = valToInd.get(diff);
            if (targetIndex != null) {
                return new int[] {targetIndex, i};
            }
            valToInd.put(nums[i], i);
        }
        return new int[0];
    }
}

class Solution {
    // M - min(nums), T - target
    // time: O(2^N * M/T)
    // space: O(2^N * M/T)
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        backtrack(nums, 0, new ArrayList<>(), 0, target, result);
        return result;
    }

    private void backtrack(
        int[] nums, int i, List<Integer> curr, int sum, int target, List<List<Integer>> result) {
        if (sum == target) {
            result.add(new ArrayList<>(curr));
            return;
        }
        for (int j = i; j < nums.length; j++) {
            if (sum + nums[j] > target) {
                break;
            }
            curr.add(nums[j]);
            backtrack(nums, j, curr, sum + nums[j], target, result);
            curr.remove(curr.size() - 1);
        }
    }
}

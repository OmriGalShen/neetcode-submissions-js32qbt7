class Solution {
    // M - min(nums), T - target
    // time: O(N^(T/M) * T/M)
    // space: O(N^(T/M) * T/M)
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        backtrack(nums, 0, new ArrayList<>(), target, result);
        return result;
    }

    private void backtrack(
        int[] nums, int i, List<Integer> curr, int target, List<List<Integer>> result) {
        if (target == 0) {
            result.add(new ArrayList<>(curr));
            return;
        }
        for (int j = i; j < nums.length; j++) {
            if (target - nums[j] < 0) {
                break;
            }
            curr.add(nums[j]);
            backtrack(nums, j, curr, target - nums[j], result);
            curr.remove(curr.size() - 1);
        }
    }
}

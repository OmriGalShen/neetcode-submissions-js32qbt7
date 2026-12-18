class Solution {
    // N - nums.length, T - target, M - min(nums)
    // time: O((T/M)^(T/M) * (T/M) + N*log(N))
    // space: output O((T/M)^(T/M) * (T/M)), aux: O(T/M)
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        backtrack(nums, 0, 0, new ArrayList<>(), target, result);
        return result;
    }

    private void backtrack(
        int[] nums, int i, int sum, List<Integer> curr, int target, List<List<Integer>> result) {
        if (sum == target) {
            result.add(new ArrayList<>(curr));
            return;
        }
        for (int j = i; j < nums.length; j++) {
            if (sum + nums[j] > target) {
                break;
            }
            curr.add(nums[j]);
            backtrack(nums, j, sum + nums[j], curr, target, result);
            curr.remove(curr.size() - 1);
        }
    }
}

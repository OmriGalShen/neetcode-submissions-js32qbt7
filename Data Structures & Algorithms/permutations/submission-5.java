class Solution {
    // time: O(N!*N)
    // space: output O(N!*N), aux O(N)
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        boolean[] visited = new boolean[nums.length];
        backtrack(nums, visited, new ArrayList<>(), result);
        return result; 
    }

    private void backtrack(int[] nums, boolean[] visited, List<Integer> curr, List<List<Integer>> result){
        if(curr.size() == nums.length){
            result.add(new ArrayList<>(curr));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(visited[i]){
                continue;
            }
            visited[i] = true;
            curr.add(nums[i]);
            backtrack(nums, visited, curr, result);
            visited[i] = false;
            curr.remove(curr.size()-1);
        }
    }
}

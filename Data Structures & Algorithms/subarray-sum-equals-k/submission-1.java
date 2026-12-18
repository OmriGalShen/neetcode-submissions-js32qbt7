class Solution {
    // time: O(N)
    // space: O(N)
    public int subarraySum(int[] nums, int k) {
        int count = 0;
        Map<Integer, Integer> sumToCount = new HashMap<>();
        sumToCount.put(0, 1);
        int sum = 0;
        for(int num:nums){
            sum += num;
            count += sumToCount.getOrDefault(sum  - k, 0);
            sumToCount.put(sum, sumToCount.getOrDefault(sum, 0)+1);
        }
        return count;
    }
}
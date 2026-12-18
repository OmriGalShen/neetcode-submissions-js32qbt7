class Solution {
    // time: O(N)
    // space: O(N)
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int num:nums){
            set.add(num);
        }
        int maxLen = 0;
        for(int num:nums){
            if(!set.contains(num-1)){
                int len = 1;
                int n = num+1;
                while(set.contains(n)){
                    n++;
                    len++;
                }
                maxLen = Math.max(maxLen, len);
            }
        }
        return maxLen;
    }
}

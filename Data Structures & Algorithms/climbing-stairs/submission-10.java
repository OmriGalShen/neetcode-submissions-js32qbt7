class Solution {
    public int climbStairs(int n) {
        return recursive(n, new HashMap<>());
    }

    private int recursive(int n, HashMap<Integer, Integer> cache) {
        if (n <= 2) {
            return n;
        }
        if (cache.containsKey(n)) {
            return cache.get(n);
        }
        int result = recursive(n - 1, cache) + recursive(n - 2, cache);
        cache.put(n, result);
        return result;
    }
}

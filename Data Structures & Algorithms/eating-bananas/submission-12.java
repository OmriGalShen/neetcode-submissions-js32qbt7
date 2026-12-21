class Solution {
    // N - piles.length, M - max(piles)
    // time: O(log(M)*N)
    // space: O(1)
    public int minEatingSpeed(int[] piles, int h) {
        int n = piles.length;
        int max = 0;
        for (int pile : piles) {
            max = Math.max(max, pile);
        }
        int l = 1, r = max;
        while (l < r) {
            int m = l + (r - l) / 2;
            if (possible(piles, m, h)) {
                r = m;
            } else {
                l = m + 1;
            }
        }
        return r;
    }

    private boolean possible(int[] piles, int k, int h) {
        int hours = 0;
        for (int pile : piles) {
            hours += Math.ceil(pile / (double) k);
            if (hours > h) {
                return false;
            }
        }
        return true;
    }
}

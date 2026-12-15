class Solution {
    // time: O(N*log(N))
    // space: O(N)
    public int lastStoneWeight(int[] stones) {
        Queue<Integer> maxHeap = new PriorityQueue<>(stones.length, Collections.reverseOrder());
        for (int stone : stones) {
            maxHeap.offer(stone);
        }
        while (maxHeap.size() > 1) {
            int w1 = maxHeap.poll();
            int w2 = maxHeap.poll();
            if (w1 > w2) {
                maxHeap.offer(w1 - w2);
            }
        }
        return maxHeap.isEmpty() ? 0 : maxHeap.peek();
    }
}

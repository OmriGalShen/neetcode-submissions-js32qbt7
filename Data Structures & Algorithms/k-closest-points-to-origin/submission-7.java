class Solution {
    // time: O(N*log(K))
    // space: O(K)
    public int[][] kClosest(int[][] points, int k) {
        Queue<int[]> maxHeap =
            new PriorityQueue<>(k, Comparator.comparingInt(p -> - 1 * (p[0] * p[0] + p[1] * p[1])));
        for (int[] point : points) {
            maxHeap.offer(point);
            if (maxHeap.size() > k) {
                maxHeap.poll();
            }
        }
        int[][] result = new int[k][2];
        int ind = 0;
        while (!maxHeap.isEmpty()) {
            result[ind] = maxHeap.poll();
            ind++;
        }
        return result;
    }
}

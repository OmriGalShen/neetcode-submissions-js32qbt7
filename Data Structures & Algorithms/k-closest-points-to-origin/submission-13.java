class Solution {
    private Random rand = new Random();
    // time: O(N*log(K))
    // space: O(K)
    public int[][] kClosest(int[][] points, int k) {
        Queue<int[]> maxHeap =
            new PriorityQueue<>(k, (a, b) -> Integer.compare(distance(b), distance(a)));
        for (int[] point : points) {
            maxHeap.offer(point);
            if (maxHeap.size() > k) {
                maxHeap.poll();
            }
        }
        int[][] result = new int[k][2];
        for (int i = 0; i < k; i++) {
            result[i] = maxHeap.poll();
        }
        return result;
    }
    private int distance(int[] point) {
        return point[0] * point[0] + point[1] * point[1];
    }
}

class Solution {
    // time: O(N*log(K))
    // space: O(K)
    public int[][] kClosest(int[][] points, int k) {
        Queue<int[]> maxHeap =
            new PriorityQueue<>(k, (a,b) -> Integer.compare(distance(b), distance(a)));
        for (int[] point : points) {
            if(maxHeap.size() < k){
                maxHeap.offer(point);
            } else if(distance(maxHeap.peek()) > distance(point)){
                maxHeap.poll();
                maxHeap.offer(point);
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

    private int distance(int[] p){
        return p[0]*p[0] + p[1]*p[1];
    }
}

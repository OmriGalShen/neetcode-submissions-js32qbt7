class Solution {
    // time: O(N*log(K))
    // space: O(K)
    public int[][] kClosest(int[][] points, int k) {
        Queue<int[]> maxHeap = new PriorityQueue<>(k, (a, b) -> Integer.compare(dist(b), dist(a)));
        for (int[] point : points) {
            maxHeap.offer(point);
            if(maxHeap.size() > k){
                maxHeap.poll();
            }
        }
        int[][] result = new int[k][2];
        for(int i=0;i<k;i++){
            result[i] = maxHeap.poll();
        }
        return result;
    }

    private int dist(int[] p){
        return p[0]*p[0] + p[1]*p[1];
    }
}

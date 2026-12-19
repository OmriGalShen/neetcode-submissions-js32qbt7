class Solution {
    // time: O(N^2*log(N))
    // space: O(N^2)
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        Queue<int[]> minHeap = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        for(int j=1;j<n;j++){
            minHeap.offer(new int[]{j, distance(points[0], points[j])});
        }
        boolean[] visited = new boolean[n];
        visited[0] = true;
        int totalCost = 0;
        int nodeCount = 1;
        while(nodeCount < n){
            int[] val = minHeap.poll();
            int p = val[0];
            int dist = val[1];
            if(visited[p]){
                continue;
            }
            totalCost += dist;
            nodeCount++;
            visited[p] = true;
            for(int i = 0; i<n;i++){
                if(i == p || visited[i]){
                    continue;
                }
                int neiDist = distance(points[p], points[i]);
                minHeap.offer(new int[]{i, neiDist});
            }
        }
        return totalCost;
    }

    private int distance(int[] p1, int[] p2){
        return Math.abs(p1[0] - p2[0]) + Math.abs(p1[1] - p2[1]);
    }
}

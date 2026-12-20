class Solution {
    // prim algo
    // time: O(N^2 * log(N^2)) = O(N^2*log(N))
    // space: O(N^2)
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        Queue<int[]> minHeap = new PriorityQueue<>(Comparator.comparingInt(e -> e[1]));
        for(int j=1;j<n;j++){
            minHeap.offer(new int[]{j, distance(points[0], points[j])});
        }
        int totalCost = 0;
        boolean[] visited = new boolean[n];
        visited[0] = true;
        int nodeCount = 1;
        while(!minHeap.isEmpty()){
            int[] val = minHeap.poll();
            int b = val[0];
            int cost = val[1];
            if(visited[b]){
                continue;
            }
            visited[b] = true;
            totalCost += cost;
            nodeCount++;
            if(nodeCount == n){
                break;
            }
            for(int i=0;i<n;i++){
                if(i == b || visited[i]){
                    continue;
                }
                minHeap.offer(new int[]{i, distance(points[b], points[i])});
            }
        }

        return totalCost;
    }

    private int distance(int[] p1, int[] p2){
        return Math.abs(p1[0]- p2[0])+Math.abs(p1[1] - p2[1]);
    }


}

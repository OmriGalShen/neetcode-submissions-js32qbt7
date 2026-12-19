class Solution {
    // time: O(N^2*log(N))
    // space: O(N^2)
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        List<List<int[]>> adj = new ArrayList<>(n);
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                int[] p1 = points[i];
                int[] p2 = points[j];
                int dist = distance(p1, p2);
                adj.get(i).add(new int[]{j, dist});
                adj.get(j).add(new int[]{i, dist});
            }
        }
        Queue<int[]> minHeap = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        for(int[] edge: adj.get(0)){
            minHeap.offer(edge);
        }
        Set<Integer> visited = new HashSet<>();
        visited.add(0);
        int totalCost = 0;
        while(visited.size() < n){
            int[] val = minHeap.poll();
            int p = val[0];
            int dist = val[1];
            if(visited.contains(p)){
                continue;
            }
            totalCost += dist;
            visited.add(p);
            for(int[] nei:adj.get(p)){
                int neiP = nei[0];
                int neiDist = nei[1];
                if(visited.contains(neiP)){
                    continue;
                }
                minHeap.offer(new int[]{neiP, neiDist});
            }
        }
        return totalCost;
    }

    private int distance(int[] p1, int[] p2){
        return Math.abs(p1[0] - p2[0]) + Math.abs(p1[1] - p2[1]);
    }
}

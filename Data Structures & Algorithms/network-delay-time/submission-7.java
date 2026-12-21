class Solution {
    // time: O(E*log(E)) = O(E*log(V))
    // space: O(E)
    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<int[]>> adj = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] edge : times) {
            int a = edge[0] - 1;
            int b = edge[1] - 1;
            int time = edge[2];
            adj.get(a).add(new int[] {b, time});
        }
        Queue<int[]> minHeap = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        minHeap.offer(new int[] {k - 1, 0});
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k-1] = 0;
        while (!minHeap.isEmpty()) {
            int[] edge = minHeap.poll();
            int node = edge[0];
            int time = edge[1];
            if (time > dist[node]) {
                continue;
            }
            for (int[] nei : adj.get(node)) {
                int neiNode = nei[0];
                int neiTime = nei[1];
                int newTime = time + neiTime;
                if (newTime < dist[neiNode]) {
                    dist[neiNode] = newTime;
                    minHeap.offer(new int[] {neiNode, newTime});
                }
            }
        }
        int maxTime = 0;
        for (int time : dist) {
            maxTime = Math.max(maxTime, time);
        }
        return (maxTime == Integer.MAX_VALUE) ? -1 : maxTime;
    }
}

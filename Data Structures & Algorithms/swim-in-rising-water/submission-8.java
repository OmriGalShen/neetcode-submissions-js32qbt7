class Solution {
    private static final int[][] DIRECTIONS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    // N - grid.length, M - grid[0].length
    // time: O(N*M*log(N*M))
    // space: O(N*M)
    public int swimInWater(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[] dist = new int[n * m];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[0] = grid[0][0];
        Queue<int[]> minHeap = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        minHeap.offer(new int[] {0, grid[0][0]});
        while (!minHeap.isEmpty()) {
            int[] val = minHeap.poll();
            int r = val[0] / m;
            int c = val[0] % m;
            int t = val[1];
            
            if(r == n-1 && c == m-1){
                return dist[val[0]];
            }
            if (dist[val[0]] < t) {
                continue;
            }
            for (int[] direction : DIRECTIONS) {
                int nr = r + direction[0];
                int nc = c + direction[1];
                if (nr < 0 || nr >= n || nc < 0 || nc >= m) {
                    continue;
                }
                int node = nr * m + nc;
                int nt = Math.max(grid[nr][nc], t);
                if (nt < dist[node]) {
                    dist[node] = nt;
                    minHeap.offer(new int[] {node, nt});
                }
            }
        }
        return dist[n * m - 1];
    }
}

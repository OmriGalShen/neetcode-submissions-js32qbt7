class Solution {
    private static final int[][] DIRECTIONS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    // time: O(N*M)
    // space: O(Min(N, M))
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        Queue<Integer> queue = new ArrayDeque<>();
        int freshCount = 0;
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < m; c++) {
                if (grid[r][c] == 1) {
                    freshCount++;
                }
                if (grid[r][c] == 2) {
                    queue.offer(r * m + c);
                }
            }
        }
        if (freshCount == 0) {
            return 0;
        }
        int timer = 0;
        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                int val = queue.poll();
                int r = val / m;
                int c = val % m;
                for (int[] direction : DIRECTIONS) {
                    int nr = r + direction[0];
                    int nc = c + direction[1];
                    if (nr >= 0 && nr < n && nc >= 0 && nc < m && grid[nr][nc] == 1) {
                        freshCount--;
                        if (freshCount == 0) {
                            return timer + 1;
                        }
                        grid[nr][nc] = 2;
                        queue.offer(nr * m + nc);
                    }
                }
            }
            timer++;
        }
        return -1;
    }
}

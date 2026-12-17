class Solution {
    private static final int[][] DIRECTIONS = {
        {1, 0}, {-1, 0}, {0, 1}, {0, -1}, {1, 1}, {1, -1}, {-1, 1}, {-1, -1}};

    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        if (grid[0][0] != 0 || grid[n - 1][n - 1] != 0) {
            return -1;
        }
        if (n == 1) {
            return 1;
        }
        int length = 1;
        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(0);
        grid[0][0] = 1;
        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                int val = queue.poll();
                int r = val / n;
                int c = val % n;
                for (int[] direction : DIRECTIONS) {
                    int nr = r + direction[0];
                    int nc = c + direction[1];
                    if (nr >= 0 && nr < n && nc >= 0 && nc < n && grid[nr][nc] == 0) {
                        if (nr == n - 1 && nc == n - 1) {
                            return length+1;
                        }
                        grid[nr][nc] = 1;
                        queue.offer(nr * n + nc);
                    }
                }
            }
            length++;
        }

        return -1;
    }
}
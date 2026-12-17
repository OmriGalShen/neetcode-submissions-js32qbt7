class Solution {
    int[][] grid;
    int N;
    int M;
    private static final int[][] DIRECTIONS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    // time: O(N*M)
    // space: O(Min(N,M))
    public int maxAreaOfIsland(int[][] grid) {
        this.grid = grid;
        this.N = grid.length;
        this.M = grid[0].length;

        int maxArea = 0;
        for (int r = 0; r < N; r++) {
            for (int c = 0; c < M; c++) {
                if (grid[r][c] == 1) {
                    int area = bfs(r, c);
                    maxArea = Math.max(maxArea, area);
                }
            }
        }
        return maxArea;
    }

    private int bfs(int r, int c) {
        grid[r][c] = 0;
        int count = 1;
        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(r * M + c);
        while (!queue.isEmpty()) {
            int val = queue.poll();
            int row = val / M;
            int col = val % M;
            for (int[] direction : DIRECTIONS) {
                int nr = row + direction[0];
                int nc = col + direction[1];
                if (nr >= 0 && nr < N && nc >= 0 && nc < M && grid[nr][nc] == 1) {
                    grid[nr][nc] = 0;
                    count += 1;
                    queue.offer(nr * M + nc);
                }
            }
        }
        return count;
    }
}

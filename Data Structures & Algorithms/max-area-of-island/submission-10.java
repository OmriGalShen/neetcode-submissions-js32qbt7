class Solution {
    int[][] grid;
    int N;
    int M;
    private static final int[][] DIRECTIONS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    // time: O(N*M)
    // space: O(N*M)
    public int maxAreaOfIsland(int[][] grid) {
        this.grid = grid;
        this.N = grid.length;
        this.M = grid[0].length;

        int maxArea = 0;
        for (int r = 0; r < N; r++) {
            for (int c = 0; c < M; c++) {
                if (grid[r][c] == 1) {
                    grid[r][c] = 0;
                    int area = dfs(r, c);
                    maxArea = Math.max(maxArea, area);
                }
            }
        }
        return maxArea;
    }

    private int dfs(int r, int c) {
        int count = 1;
        for (int[] direction : DIRECTIONS) {
            int nr = r + direction[0];
            int nc = c + direction[1];
            if (nr >= 0 && nr < N && nc >= 0 && nc < M && grid[nr][nc] == 1) {
                grid[nr][nc] = 0;
                count += dfs(nr, nc);
            }
        }
        return count;
    }
}

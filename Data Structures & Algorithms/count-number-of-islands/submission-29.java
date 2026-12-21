class Solution {
    char[][] grid;
    int N;
    int M;
    private static final int[][] DIRECTIONS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    // time: O(N*M)
    // space: O(min(N,M))
    public int numIslands(char[][] grid) {
        this.grid = grid;
        this.N = grid.length;
        this.M = grid[0].length;
        int count = 0;
        for (int r = 0; r < N; r++) {
            for (int c = 0; c < M; c++) {
                if (grid[r][c] == '1') {
                    count++;
                    bfs(r, c);
                }
            }
        }
        return count;
    }

    private void bfs(int r, int c) {
        grid[r][c] = '0';
        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(r * M + c);
        while (!queue.isEmpty()) {
            int val = queue.poll();
            r = val / M;
            c = val % M;
            for (int[] direction : DIRECTIONS) {
                int nr = r + direction[0];
                int nc = c + direction[1];
                if (nr >= 0 && nr < N && nc >= 0 && nc < M && grid[nr][nc] == '1') {
                    grid[nr][nc] = '0';
                    queue.offer(nr * M + nc);
                }
            }
        }
    }
}

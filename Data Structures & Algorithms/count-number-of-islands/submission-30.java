class Solution {
    char[][] grid;
    int N;
    int M;
    private static final int[][] DIRECTIONS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    // time: O(N*M)
    // space: O(N*M)
    public int numIslands(char[][] grid) {
        this.grid = grid;
        this.N = grid.length;
        this.M = grid[0].length;
        int count = 0;
        boolean[] visited = new boolean[N*M];
        for (int r = 0; r < N; r++) {
            for (int c = 0; c < M; c++) {
                if (grid[r][c] == '1' && !visited[r*M+c]) {
                    count++;
                    bfs(r, c, visited);
                }
            }
        }
        return count;
    }

    private void bfs(int r, int c, boolean[] visited) {
        visited[r*M+c] = true;
        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(r * M + c);
        while (!queue.isEmpty()) {
            int val = queue.poll();
            r = val / M;
            c = val % M;
            for (int[] direction : DIRECTIONS) {
                int nr = r + direction[0];
                int nc = c + direction[1];
                int nv = nr*M+nc;
                if (nr >= 0 && nr < N && nc >= 0 && nc < M && !visited[nv] && grid[nr][nc] == '1') {
                    visited[nv] = true;
                    queue.offer(nv);
                }
            }
        }
    }
}

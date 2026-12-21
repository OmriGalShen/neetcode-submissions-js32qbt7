class Solution {
    private static final int[][] DIRECTIONS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    // multi source BFS
    // time: O(E+V)
    // space: O(V)
    public void islandsAndTreasure(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        Queue<Integer> queue = new ArrayDeque<>();
        //boolean[] visited = new boolean[n * m];
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < m; c++) {
                if (grid[r][c] == 0) {
                    queue.offer(r * m + c);
                    //visited[r * m + c] = true;
                }
            }
        }
        int len = 1;
        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                int val = queue.poll();
                int r = val / m;
                int c = val % m;
                for (int[] direction : DIRECTIONS) {
                    int nr = r + direction[0];
                    int nc = c + direction[1];
                    if (nr >= 0 && nr < n && nc >= 0 && nc < m && grid[nr][nc] == Integer.MAX_VALUE){
                        grid[nr][nc] = len;
                        queue.offer(nr*m+nc);
                    }
                }
            }
            len++;
        }
    }
}

class Solution {
    private static final int[][] DIRECTIONS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    // N - image.length, M - image[1].length
    // time: O(N*M)
    // space: O(Min(M,N))
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        if (image[sr][sc] == color) {
            return image;
        }
        bfs(image, sr, sc, color);
        return image;
    }

    private void bfs(int[][] image, int sr, int sc, int color) {
        int n = image.length;
        int m = image[0].length;
        int sColor = image[sr][sc];
        image[sr][sc] = color;
        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(sr * m + sc);
        while (!queue.isEmpty()) {
            int val = queue.poll();
            int r = val / m;
            int c = val % m;
            for (int[] direction : DIRECTIONS) {
                int nr = r + direction[0];
                int nc = c + direction[1];
                if (nr >= 0 && nr < image.length && nc >= 0 && nc < image[0].length
                    && image[nr][nc] == sColor) {
                    image[nr][nc] = color;
                    queue.offer(nr * m + nc);
                }
            }
        }
    }
}
class Solution {
    private Random rand = new Random();
    // time: avg O(N) worst O(N^2)
    // space: O(N)
    public int[][] kClosest(int[][] points, int k) {
        int l = 0, r = points.length - 1;
        int[][] result = new int[k][2];
        while (l <= r) {
            int pivot = partiation(points, l, r);
            if (pivot == k - 1) {
                for (int i = 0; i < k; i++) {
                    result[i] = points[i];
                }
                break;
            } else if (pivot < k - 1) {
                l = pivot + 1;
            } else {
                r = pivot - 1;
            }
        }
        return result;
    }

    private int partiation(int[][] points, int l, int r) {
        if (l == r) {
            return l;
        }
        int pivot = l + rand.nextInt(r - l + 1);
        swap(points, pivot, r);
        int i = l;
        int distR = dist(points[r]);
        for (int j = l; j < r; j++) {
            if (dist(points[j]) <= distR) {
                swap(points, i, j);
                i++;
            }
        }
        swap(points, i, r);
        return i;
    }

    private void swap(int[][] points, int l, int r) {
        int[] temp = points[l];
        points[l] = points[r];
        points[r] = temp;
    }

    private int dist(int[] p) {
        return p[0] * p[0] + p[1] * p[1];
    }
}

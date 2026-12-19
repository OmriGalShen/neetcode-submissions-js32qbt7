class Solution {
    private static class UnionFind {
        int[] parent;
        int[] size;

        public UnionFind(int n) {
            parent = new int[n];
            size = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
                size[i] = 1;
            }
        }

        public int find(int v) {
            if (v != parent[v]) {
                parent[v] = find(parent[v]);
            }
            return parent[v];
        }

        public boolean union(int v, int u) {
            v = find(v);
            u = find(u);
            if (v == u) {
                return false;
            }
            if (size[v] < size[u]) {
                parent[v] = u;
                size[u] += size[v];
            } else {
                parent[u] = v;
                size[v] += size[u];
            }
            return true;
        }
    }

    // time: O(E^2logV)
    // space: O(E)
    public List<List<Integer>> findCriticalAndPseudoCriticalEdges(int n, int[][] edges) {
        List<List<Integer>> result = new ArrayList<>();

        int minCost = mst(n, edges, null, null);

        Set<Integer> criticalEdges = new HashSet<>();
        for (int i = 0; i < edges.length; i++) {
            int[] edge = edges[i];
            if (mst(n, edges, null, edge) != minCost) {
                criticalEdges.add(i);
            }
        }
        Set<Integer> semiCriticalEdges = new HashSet<>();
        for (int i = 0; i < edges.length; i++) {
            int[] edge = edges[i];
            if (criticalEdges.contains(i)) {
                continue;
            }
            if (mst(n, edges, edge, null) == minCost) {
                semiCriticalEdges.add(i);
            }
        }

        return List.of(new ArrayList(criticalEdges), new ArrayList(semiCriticalEdges));
    }

    private int mst(int n, int[][] edges, int[] mustUseEdge, int[] notUseEdge) {
        Queue<int[]> minHeap = new PriorityQueue<>(Comparator.comparingInt(a -> a[2]));
        for (int[] edge : edges) {
            if (edge == notUseEdge) {
                continue;
            }
            minHeap.offer(edge);
        }
        UnionFind uf = new UnionFind(n);
        int edgeCount = 0;
        int totalCost = 0;

        if (mustUseEdge != null) {
            int a = mustUseEdge[0];
            int b = mustUseEdge[1];
            int cost = mustUseEdge[2];
            uf.union(a, b);
            edgeCount++;
            totalCost = cost;
        }

        while (edgeCount < n - 1) {
            if (minHeap.isEmpty()) {
                return -1;
            }
            int[] edge = minHeap.poll();
            int a = edge[0];
            int b = edge[1];
            int cost = edge[2];
            if (!uf.union(a, b)) {
                continue;
            }
            edgeCount++;
            totalCost += cost;
        }
        return totalCost;
    }
}
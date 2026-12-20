class Solution {
    private static class UnionFind{
        int[] parent;
        int[] size;

        public UnionFind(int n){
            parent = new int[n];
            size = new int[n];
            for(int i=0;i<n;i++){
                parent[i] = i;
                size[i] = 1;
            }
        }

        public int find(int v){
            if(v != parent[v]){
                parent[v] = find(parent[v]);
            }
            return parent[v];
        }

        public boolean union(int v, int u){
            v = find(v);
            u = find(u);
            if(v == u){
                return false;
            }
            if(size[v] < size[u]){
                parent[v] = u;
                size[u] += size[v];
            } else{
                parent[u] = v;
                size[v] += size[u];
            }
            return true;
        } 
    }
    // Kruskal algo
    // time: O(N^2*log(N))
    // space: O(N^2)
    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        UnionFind uf = new UnionFind(n);
        Queue<int[]> minHeap = new PriorityQueue<>(Comparator.comparingInt(e -> e[2]));
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                minHeap.offer(new int[]{i, j, distance(points[i], points[j])});
            }
        }
        int edgeCount = 0;
        int totalCost = 0;
        while(edgeCount < n-1){
            int[] edge = minHeap.poll();
            int a = edge[0];
            int b = edge[1];
            int cost = edge[2];
            if(!uf.union(a,b)){
                continue;
            }
            totalCost += cost;
            edgeCount++;
        }
        return totalCost;
    }

    private int distance(int[] p1, int[] p2){
        return Math.abs(p1[0]- p2[0])+Math.abs(p1[1] - p2[1]);
    }


}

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

    // time: O(E* alpha(V)) ~ O(V)
    // space: O(V)
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        UnionFind uf = new UnionFind(n);
        for(int[] edge: edges){
            int v = edge[0]-1;
            int u = edge[1]-1;
            if(!uf.union(v, u)){
                return edge;
            }
        }
        return new int[0];
    }
}

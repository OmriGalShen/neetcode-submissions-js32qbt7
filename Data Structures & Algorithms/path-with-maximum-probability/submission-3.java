class Solution {
    // time: O(E*log(E)) = O(E*log(V))
    // space: O(E+V)
    public double maxProbability(int n, int[][] edges, double[] succProb, int start_node, int end_node) {
        double[] dist = new double[n];
        dist[start_node] = 1;
        List<List<double[]>> adj = new ArrayList<>(n);
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++){
            int[] edge = edges[i];
            int a = edge[0];
            int b = edge[1];
            double p = succProb[i];
            adj.get(a).add(new double[]{b, p});
            adj.get(b).add(new double[]{a, p});
        }
        Queue<double[]> maxHeap = new PriorityQueue<>((a, b) -> Double.compare(b[1], a[1]));
        maxHeap.offer(new double[]{start_node, 1});
        while(!maxHeap.isEmpty()){
            double[] val = maxHeap.poll();
            int node = (int) val[0];
            double p = val[1];
            if(node == end_node){
                return p;
            }
            if(dist[node] > p){
                continue;
            }
            for(double[] nei:adj.get(node)){
                int neiNode = (int) nei[0];
                double neiProb = nei[1];
                double newProb = p * neiProb;
                if(newProb > dist[neiNode]){
                    dist[neiNode] = newProb;
                    maxHeap.offer(new double[]{neiNode, newProb});
                }
            }
        }
        return 0;
    }
}
class Solution {
    // time: O(E + V)
    // space: O(E + V)
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>(numCourses);
        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] prerequisite : prerequisites) {
            int a = prerequisite[0];
            int b = prerequisite[1];
            adj.get(b).add(a);
        }
        int[] state = new int[numCourses]; // 0 - Unvisited, 1 Visitng, 2 - Visited
        for (int i = 0; i < numCourses; i++) {
            if (hasCycle(i, adj, state)) {
                return false;
            }
        }
        return true;
    }

    private boolean hasCycle(int i, List<List<Integer>> adj, int[] state) {
        if (state[i] == 2) {
            return false;
        }
        if(state[i] == 1){
            return true;
        }
        state[i] = 1;
        for (int nei : adj.get(i)) {
            if (hasCycle(nei, adj, state)) {
                return true;
            }
        }
        state[i] = 2;
        return false;
    }
}

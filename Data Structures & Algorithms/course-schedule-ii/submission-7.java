class Solution {
    // time: O(E+V)
    // space: O(E+V)
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<Integer> result = new ArrayList<>();
        List<List<Integer>> adj = new ArrayList<>(numCourses);
        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] prerequisite : prerequisites) {
            int a = prerequisite[0];
            int b = prerequisite[1];
            adj.get(a).add(b);
        }

        int[] state = new int[numCourses]; // 0 - unvisited, 1 - visitng, 2 - visited
        for (int i = 0; i < numCourses; i++) {
            if (state[i] == 0 && dfs(i, adj, state, result)) {
                return new int[0];
            }
        }
        int[] output = new int[numCourses];
        for (int i = 0; i < numCourses; i++) {
            output[i] = result.get(i);
        }
        return output;
    }

    private boolean dfs(int i, List<List<Integer>> adj, int[] state, List<Integer> result) {
        if (state[i] == 2) {
            return false;
        }
        if (state[i] == 1) {
            return true;
        }
        state[i] = 1;
        for (int nei : adj.get(i)) {
            if (dfs(nei, adj, state, result)) {
                return true;
            }
        }
        state[i] = 2;
        result.add(i);
        return false;
    }
}

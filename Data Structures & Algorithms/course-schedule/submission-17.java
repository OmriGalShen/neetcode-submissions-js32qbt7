class Solution {
    // time: O(E+V)
    // space: O(E+V)
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> depToCourses = new ArrayList<>(numCourses);
        for (int i = 0; i < numCourses; i++) {
            depToCourses.add(new ArrayList<>());
        }
        for (int[] prerequisite : prerequisites) {
            int a = prerequisite[0];
            int b = prerequisite[1];
            depToCourses.get(a).add(b);
        }
        int[] state = new int[numCourses];
        for (int i = 0; i < numCourses; i++) {
            if (state[i] == 0) {
                if (dfs(i, state, depToCourses)) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean dfs(int i, int[] state, List<List<Integer>> depToCourses) {
        if (state[i] == 2) {
            return false;
        }
        if (state[i] == 1) {
            return true;
        }
        state[i] = 1;
        for (int nei : depToCourses.get(i)) {
            if (dfs(nei, state, depToCourses)) {
                return true;
            }
        }
        state[i] = 2;
        return false;
    }
}

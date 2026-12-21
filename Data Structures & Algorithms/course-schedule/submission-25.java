class Solution {
    // Kahn algo
    // time: O(E+V)
    // space: O(V)
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int[] courseDepCount = new int[numCourses];
        List<List<Integer>> depToCourses = new ArrayList<>(numCourses);
        for (int i = 0; i < numCourses; i++) {
            depToCourses.add(new ArrayList<>());
        }
        for (int[] prerequisite : prerequisites) {
            int a = prerequisite[0];
            int b = prerequisite[1];
            depToCourses.get(b).add(a);
            courseDepCount[a]++;
        }
        Queue<Integer> queue = new ArrayDeque<>();
        int courseTaken = 0;
        for (int i = 0; i < numCourses; i++) {
            if (courseDepCount[i] == 0) {
                queue.offer(i);
                courseTaken++;
            }
        }
        while (!queue.isEmpty()) {
            int course = queue.poll();
            for (int nei : depToCourses.get(course)) {
                courseDepCount[nei]--;
                if (courseDepCount[nei] == 0) {
                    queue.offer(nei);
                    courseTaken++;
                }
            }
        }
        return courseTaken == numCourses;
    }
}

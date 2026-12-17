class Solution {
    // time: O(E+V)
    // space: O(V)
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int[] courseToDep = new int[numCourses];
        List<List<Integer>> depToCourses = new ArrayList<>(numCourses);
        for (int i = 0; i < numCourses; i++) {
            depToCourses.add(new ArrayList<>());
        }
        for (int[] prerequisite : prerequisites) {
            int a = prerequisite[0];
            int b = prerequisite[1];
            courseToDep[a]++;
            depToCourses.get(b).add(a);
        }
        int courseCount = 0;
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < numCourses; i++) {
            if (courseToDep[i] == 0) {
                queue.offer(i);
                courseCount++;
            }
        }
        while (!queue.isEmpty()) {
            int course = queue.poll();
            for (int nei : depToCourses.get(course)) {
                courseToDep[nei]--;
                if (courseToDep[nei] == 0) {
                    courseCount++;
                    queue.offer(nei);
                }
            }
        }
        return courseCount == numCourses;
    }
}

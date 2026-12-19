class Solution {
    // time: O(E+V)
    // space: O(E+V)
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        int[] courseDepCount = new int[numCourses];
        List<List<Integer>> depToCourses = new ArrayList<>(numCourses);
        for (int i = 0; i < numCourses; i++) {
            depToCourses.add(new ArrayList<>());
        }
        for (int[] prerequisite : prerequisites) {
            int a = prerequisite[0];
            int b = prerequisite[1];
            courseDepCount[a]++;
            depToCourses.get(b).add(a);
        }
        Queue<Integer> queue = new ArrayDeque<>();

        for (int i = 0; i < numCourses; i++) {
            if (courseDepCount[i] == 0) {
                queue.offer(i);
            }
        }
        int[] result = new int[numCourses];
        int index = 0;
        while (!queue.isEmpty()) {
            int course = queue.poll();
            result[index] = course;
            index++;
            for (int nei : depToCourses.get(course)) {
                courseDepCount[nei]--;
                if (courseDepCount[nei] == 0) {
                    queue.offer(nei);
                }
            }
        }
        return (index == numCourses) ? result : new int[0];
    }
}

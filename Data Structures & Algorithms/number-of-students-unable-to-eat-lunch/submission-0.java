class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        Queue<Integer> queue = new ArrayDeque<>();
        for (int student : students) {
            queue.offer(student);
        }
        for (int sandwich : sandwiches) {
            int size = queue.size();
            int i = 0;
            while (i < size) {
                int student = queue.poll();
                if (student == sandwich) {
                    break;
                } else {
                    queue.offer(student);
                }
                i++;
            }
            if (i == size) {
                return i;
            }
        }
        return 0;
    }
}
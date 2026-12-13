class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {

        //list where index represents a course # and list represents what is unlocked
        List<List<Integer>> coursesToUnlock = new ArrayList<>();

        //index represents a course # and how many prerequisites remain until its unlocked
        int[] remainingPrereq = new int[numCourses];

        for(int i = 0; i < numCourses; i++){
            coursesToUnlock.add(new ArrayList<>());
        }

        for(int[] pre : prerequisites){
            int course = pre[0];
            int prerequisiteCourse = pre[1];

            coursesToUnlock.get(prerequisiteCourse).add(course);
            remainingPrereq[course]++;
        }

        Queue<Integer> availableCourses = new ArrayDeque<>();

        for (int course = 0; course < numCourses; course++){
            if(remainingPrereq[course] == 0){
                availableCourses.offer(course);
            }
        }

        int completedCourses = 0;

        while (!availableCourses.isEmpty()){
            int current = availableCourses.poll();
            completedCourses++;

            for (int dependentCourse : coursesToUnlock.get(current)){
                remainingPrereq[dependentCourse]--;
                if (remainingPrereq[dependentCourse] == 0){
                    availableCourses.offer(dependentCourse);
                }
            }
        }
        return completedCourses == numCourses;
    }
}

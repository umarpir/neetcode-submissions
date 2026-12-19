class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
                // create a lis[][], index = course # nestedlist = courses that are unlocked
        // create a int[], index = course #, value = how many prereq left
        // go through list and add each one to each list
        // BFS - create queue and add course with no prereqs
        // Poll the queue, see which items are unlocked and decrement
        // from each one of the prereq list.

        // list where index = course #, nestedlist = courses that is unlocked
        List<List<Integer>> coursesToUnlock = new ArrayList<>();

        // index = course #, value = number of prereqs left to take
        int[] prereqCourses = new int[numCourses];


        for (int i = 0; i < numCourses; i++){
            coursesToUnlock.add(new ArrayList<>());
        }

        for(int [] pre : prerequisites){
            int prereqCourse = pre[1];
            int course = pre[0];

            prereqCourses[course]++;
            coursesToUnlock.get(prereqCourse).add(course);
        }

        Queue<Integer> queue = new ArrayDeque<>();
        int coursesTaken = 0;

        for(int i = 0; i < numCourses; i++){
            if(prereqCourses[i] == 0){
                queue.offer(i);
            }
        }

        while(!queue.isEmpty()){
            int currentCourse = queue.poll();
            coursesTaken++;

            for(int course : coursesToUnlock.get(currentCourse)){
                prereqCourses[course]--;

                if(prereqCourses[course] == 0){
                    queue.add(course);
                }
            }
        }

        return coursesTaken == numCourses;
    
    }
}

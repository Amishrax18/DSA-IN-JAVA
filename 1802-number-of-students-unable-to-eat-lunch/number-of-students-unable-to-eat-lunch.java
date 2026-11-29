class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        Queue<Integer> q= new LinkedList<>();

        /// student ko q me add krdete haiii

        for(int i=0;i<students.length;i++){
            q.offer(students[i]);

        }

        int i=0;
        int unable=0;

        while(!q.isEmpty()){
            int student=q.poll();
            if(student==sandwiches[i]){
                i++;
                unable=0;

            }
            else{
                //student!=sandwiches[i]
                q.offer(student);
                unable++;            
            }
            if(unable==q.size()){
                return q.size();

            }

        }
        return unable;
    }
}
class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
         Deque<Integer> rem = new ArrayDeque<>();

        for(int j = 0; j < students.length; j++) {
            rem.addLast(students[j]);
        }
        int count = 0, check = 0;
        for(int i = 0; i < sandwiches.length; ) {
            if(rem.getFirst() == sandwiches[i]) {
                rem.pollFirst();
                count++;
                check = 0;
                i++;
            } else {
                int temp = rem.pollFirst();
                check++;
                rem.addLast(temp);
                if(check == students.length) break;
            }
        }
        
        return students.length - count;
    }
}
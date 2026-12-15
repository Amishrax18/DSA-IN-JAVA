class Solution {
    public boolean validateStackSequences(int[] pushed, int[] popped) {
        Deque<Integer> st = new ArrayDeque<>();
        int i=0;
        for(int num: pushed){
            st.push(num);
            while(!st.isEmpty() && i < popped.length && st.peek() == popped[i]){
                st.pop();
                i++;
            }
        }
        if(st.isEmpty()){
            return true;
        }
        return false;
    }
}
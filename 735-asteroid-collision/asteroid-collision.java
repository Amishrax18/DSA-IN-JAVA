class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> st= new ArrayDeque<>();
        for(int a: asteroids){
            boolean destroyed=false;
            while(!st.isEmpty() && a <0 &&st.peek() >0){
                if(st.peek() == -a){
                    st.pop();
                    destroyed=true;
                    break;
                }
                else if(st.peek() > -a){
                    destroyed=true;
                    break;
                }
                else{
                    //st.peek()<-a
                    //is condition me jo stack me element pada hai wo destoyed ho jaayega 
                    st.pop();
                }
            }
            if(!destroyed){
                st.push(a);
            }
        }
       int[] ans = new int[st.size()];

        for (int i = ans.length-1; i >=0; i--) {
            ans[i] = st.pop();
        }
        return ans;
    }
}
class Solution {
    public String makeGood(String s) {
        Deque<Character> st= new ArrayDeque<>();
        
        for(char ch: s.toCharArray()){
            
            if(st.isEmpty()){
                st.push(ch);
            }
            else if(Math.abs(st.peek() - ch) != 32){
                st.push(ch);
            }
            else{
                st.pop();
            }
            
        }
        StringBuilder ans= new StringBuilder();
        while(!st.isEmpty()){
            ans.append(st.pop());
        }

        return ans.reverse().toString();

    }
}
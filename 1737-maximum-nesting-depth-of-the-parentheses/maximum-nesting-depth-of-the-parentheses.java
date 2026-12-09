class Solution {
    public int maxDepth(String s) {
        Deque<Character> st= new ArrayDeque<>();
        int maxDepth=0;
       
        for(char ch: s.toCharArray()){
            if(ch=='('){
                st.push(ch);
                
                maxDepth=Math.max(st.size(),maxDepth);
            }
            else if(ch==')'){
                
                st.pop();
                
            }
           
        }
        return maxDepth;
    }
}
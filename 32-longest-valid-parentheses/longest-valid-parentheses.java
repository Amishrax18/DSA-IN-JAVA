class Solution {
    public int longestValidParentheses(String s) {
        Deque<Integer> st = new ArrayDeque<>();
        st.push(-1);

        int maxLen=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='('){
                st.push(i);
            }
            else{
                st.pop();
                //agar jo pop hua hai wo 1 opening bracket ka index nhi tha then 
                //pakka stack empty tha
                if(st.isEmpty()){
                    //invalid case reset krdo
                    st.push(i);
                }
                else{
                    int currentLen=i-st.peek();
                    maxLen=Math.max(maxLen,currentLen);
                }
            }
        }
        return maxLen;
    }
}
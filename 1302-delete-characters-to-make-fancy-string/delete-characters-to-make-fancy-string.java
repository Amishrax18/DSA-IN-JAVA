class Solution {
    public String makeFancyString(String s) {
        Deque<Character> st= new ArrayDeque<>();
        for (char ch : s.toCharArray()) {

            if (st.size() >= 2) {
                char ch1 = st.pop();
                char ch2 = st.pop();

                if (ch1 == ch && ch2 == ch) {
                    st.push(ch2);
                    st.push(ch1);
                    continue;
                }

                st.push(ch2);
                st.push(ch1);
            }

            st.push(ch);
        }
            

        
        StringBuilder ans=new StringBuilder();
        while(!st.isEmpty()){
            ans.append(st.pop());

        }
        return ans.reverse().toString();

    }

}
class Solution {
    public String reverseParentheses(String s) {
        Deque<Character> st = new ArrayDeque<>();
        StringBuilder temp= new StringBuilder();
        StringBuilder ans= new StringBuilder();
        for(char ch : s.toCharArray()){
            if(ch=='('){
                st.push(ch);
            }
            if(Character.isLetter(ch)){
                st.push(ch);
            }
            if(ch==')'){
                while(st.peek()!='('){
                    temp.append(st.pop());
                }
                st.pop();
                
                for(int i=0;i<temp.length();i++){
                    st.push(temp.charAt(i));
                }
                temp.setLength(0);
            }
         
        }
        while(!st.isEmpty()){
            ans.append(st.pop());
        }
        return ans.reverse().toString();

    }
}
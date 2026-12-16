class Solution {
    public String removeStars(String s) {
        Deque<Character> st=new ArrayDeque<>();
        for(char ch: s.toCharArray()){
            if(Character.isLetter(ch)){
                st.push(ch);
            }
            else{
                st.pop();
            }
        }
        StringBuilder ans=new StringBuilder();
        while(!st.isEmpty()){
            ans.append(st.pop());

        }
        return ans.reverse().toString();
    }
}
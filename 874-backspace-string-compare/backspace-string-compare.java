class Solution {
    public boolean backspaceCompare(String s, String t) {
        Deque<Character> st=new ArrayDeque<>();
        for(char ch: s.toCharArray()){
            if(ch!='#'){
                st.push(ch);
            }
            else{
                //ch==#
                if(!st.isEmpty())
                    st.pop();
            }
        }
        StringBuilder ans=new StringBuilder();
        while(!st.isEmpty()){
            ans.append(st.pop());
        }
        ans.reverse();
        Deque<Character> st2=new ArrayDeque<>();
        for(char ch: t.toCharArray()){
            if(ch!='#'){
                st2.push(ch);
            }
            else{
                //ch==#
                if(!st2.isEmpty())
                st2.pop();
            }
        }
        StringBuilder ans2=new StringBuilder();
        while(!st2.isEmpty()){
            ans2.append(st2.pop());
        }
        ans2.reverse();

        return ans.toString().equals(ans2.toString());
    }
}
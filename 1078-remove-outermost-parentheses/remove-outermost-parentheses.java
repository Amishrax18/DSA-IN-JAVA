class Solution {
    public String removeOuterParentheses(String s) {
        // StringBuilder ans= new StringBuilder();
        // int depth=0;
        // for(char ch: s.toCharArray()){
        //     if(ch=='('){
        //         depth++;
        //         if(depth!=1){
        //             ans.append(ch);
        //         }
        //     }
        //     else{
        //         //ch==')'
        //         if(depth!=1){

        //             ans.append(ch);
        //         }
        //         depth--;
        //     }
        // }
        // return ans.toString();

        ///STACK APPROACH
        Deque<Character> st= new ArrayDeque<>();
        StringBuilder ans= new StringBuilder();
        for(char ch: s.toCharArray()){
            if(ch=='('){
                if(!st.isEmpty()){
                    
                    ans.append(ch);
                }
                st.push(ch);
            }
            else{
                //ch==')'
                st.pop();
                if(!st.isEmpty()){
                    ans.append(ch);
                }
            }
        }
        return ans.toString();

    }

}
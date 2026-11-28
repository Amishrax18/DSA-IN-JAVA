class Solution {
    public int minAddToMakeValid(String s) {
        // int open=0;
        // int additions=0;
        // for(char ch: s.toCharArray()){
        //     if(ch=='('){
        //         open++;
        //     }
        //     else{
        //         //ch=')'
        //         if(open>0){
        //             open--;
        //         }
        //         else{
        //             additions++;
        //         }
        //     }
        // }
        // return open+additions;
        int additions=0;
        Deque<Character> st = new ArrayDeque<>();
        for(char ch : s.toCharArray()){
            if(ch=='('){
                st.push(ch);
            }
            else{
                //ch=')'
                if(st.isEmpty()){
                    additions++;
                }
                else{
                    //opening brackets present hai
                    st.pop();
                }
            }
        }
        return additions+st.size();
    }
}
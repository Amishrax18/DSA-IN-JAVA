class Solution {
    public int scoreOfParentheses(String s) {
        Deque<Integer> st=new ArrayDeque<>();
        
        for(char ch: s.toCharArray()){
            if(ch=='('){
                st.push(0);
            }
            else{
                //ch==')'
                int sum=0;
                while(st.peek()!=0){
                    sum+=st.pop();
                }
                st.pop();
                if(sum==0){
                    st.push(1);
                }
                else{
                    st.push(2*sum);
                }
            }
        }
        int ans = 0;

        while (!st.isEmpty()) {
        ans += st.pop();
        }

        return ans;
    }
}
class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> st = new ArrayDeque<>();

        for (String str : tokens) {
            if (str.equals("+") || str.equals("-") || str.equals("*")||str.equals("/")) {
                int a2 = st.pop();
                int a1 = st.pop();
                int s = 0;

                if(str.equals("+")) s = a1 + a2;
                else if(str.equals("-")) s = a1 - a2;
                else if(str.equals("*")) s = a1 * a2;
                else if(str.equals("/")) s = a1 / a2;

                st.push(s);
            } else{
                st.push(Integer.parseInt(str));
            }
        }

        return st.peek();
    }
}
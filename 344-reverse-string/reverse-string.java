class Solution {
    public void reverseString(char[] s) {
        // int start = 0;
        // int end = s.length - 1;

        // while (start < end) {
        //     char temp = s[start];
        //     s[start] = s[end];
        //     s[end] = temp;

        //     start++;
        //     end--;
        // }
        Deque<Character> st = new ArrayDeque<>();
        
        for(char ch : s){
            st.push(ch);
        }
        int i=0;
         while(!st.isEmpty()) {
            s[i] = st.pop();
            i++;
        }
        
    }
}
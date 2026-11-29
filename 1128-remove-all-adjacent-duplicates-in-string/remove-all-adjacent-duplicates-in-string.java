class Solution {
    public String removeDuplicates(String s) {
        Deque<Character> st= new ArrayDeque<>();
        for(char ch: s.toCharArray()){
            if(!st.isEmpty()){
                if(st.peek()==ch){
                    st.pop();
                }  
                else{
                    st.push(ch);
                }
              }
            else{
                st.push(ch);
            }

        }
        //agar stack empty hoga then hum empty string bhej denge agr nhi hoga then hu log stringbuilder ka use krke string bana lenge but reverse order me elements aayenge stack se to hum 1 baar reverse krdenge 
        StringBuilder str = new StringBuilder();
        while(!st.isEmpty()){
            str.append(st.peek());
            st.pop();
                }

            return str.reverse().toString();
            }
}
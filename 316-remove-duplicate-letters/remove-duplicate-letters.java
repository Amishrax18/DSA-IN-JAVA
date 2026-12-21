class Solution {
    public String removeDuplicateLetters(String s) {
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            map.put(s.charAt(i),i);
        }
        Deque<Character> st= new ArrayDeque<>();
        boolean[] visited = new boolean[26];
        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if(visited[ch-'a']){
                continue;
            }
            while(!st.isEmpty() && st.peek()>ch && map.get(st.peek())>i){
                char removed=st.pop();
                visited[removed-'a']=false;
            }
            st.push(ch);
            visited[ch-'a']=true;
        }
        StringBuilder ans= new StringBuilder();
        while(!st.isEmpty()){
            ans.append(st.pop());
        }
        return ans.reverse().toString();
    }
}
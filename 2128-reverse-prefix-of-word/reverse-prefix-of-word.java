class Solution {
    public String reversePrefix(String word, char ch) {
        Deque<Character> st=new ArrayDeque<>();
        int index=0;
        boolean found=false;
        for(char c: word.toCharArray()){
            if(c!=ch){
                st.push(c);
                index++;
            }
            else if(c==ch){
                st.push(c);
                index++;
                found=true;
                break;
            }
        }
        StringBuilder ans=new StringBuilder();
        while(!st.isEmpty()){
            ans.append(st.pop());
        }
        ans.append(word.substring(index));
        if(!found){
            return word;
        }
        return ans.toString();
    }
}
class Solution {
    public boolean isPalindrome(String s) {
        // s = s.toLowerCase();
        // s = s.replaceAll("[^a-z0-9]", "");

        // int left=0;
        // int right=s.length()-1;

      

        // while(left<right){
        //     if(s.charAt(left)!=s.charAt(right)){
        //         return false;
        //         }

        //     else{
        //        left++;
        //        right--;
        //     }
         
        // }
        // return true;

        Deque<Character> st = new ArrayDeque<>();
        StringBuilder original = new StringBuilder();
        StringBuilder ans = new StringBuilder();
        for(char ch : s.toCharArray()){
            if(Character.isLetterOrDigit(ch)){
                ch=Character.toLowerCase(ch);
                original.append(ch);
                st.push(ch);

            }

            
        }
        while(!st.isEmpty()){
            ans.append(st.pop());

        }

       return original.toString().equals(ans.toString());

    }
}
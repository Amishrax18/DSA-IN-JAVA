class Solution {
    // private void reverse(char[] arr,int left,int right){
    //     while(left<right){
    //         char temp=arr[left];
    //         arr[left]=arr[right];
    //         arr[right]=temp;
    //         left++;
    //         right--;
    //     }
        
    // }
    public String reverseWords(String s) {
    //     char[] arr=s.toCharArray();
    //     int left=0;
    //     int right=0;
    //     while(right<arr.length){
    //         if(arr[right]==' '){
    //             reverse(arr,left,right-1);
    //             left=right+1;
    //         }
    //         right++;

    //     }
    //     //reverse last word
    //         reverse(arr,left,right-1);
    //         return new String(arr); 
        Deque<Character> st = new ArrayDeque<>();
        StringBuilder ans = new StringBuilder();
        for(char ch : s.toCharArray()){
            
            if(ch == ' '){
            // Stack ke saare characters pop karo
                while(!st.isEmpty()){
                    ans.append(st.pop());
                    }
            // Space ko answer mein append karo
                ans.append(" ");
            }
            else{
                st.push(ch);
            }
        }
        
            while(!st.isEmpty()){
                    ans.append(st.pop());
                    }
        
        return ans.toString();


        }
}
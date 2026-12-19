/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public int[] nextLargerNodes(ListNode head) {
        //ll ko array me convert kr dete hai
        List<Integer> list=new ArrayList<>();
        ListNode temp=head;  
        while(temp!=null){
            list.add(temp.val);
            temp=temp.next;
        }
        //main logic
        int n=list.size();
        int[] ans= new int[n];

        Deque<Integer> st=new ArrayDeque<>();
        // for(int i=0;i<n;i++){
        //     //Har index ke liye next greater element mil jaayega
        //     while(!st.isEmpty() && list.get(i)>list.get(st.peek())){
        //         int previous=st.pop();
        //         ans[previous]=list.get(i);
        //     }
        //     //baaki curr element ke index ko mujhe store to krna hi padega
        //     st.push(i);
        // }
        for(int i=n-1;i>=0;i--){
            while(st.size()>0 && list.get(st.peek())<= list.get(i)){
                st.pop();
            }
            if(st.isEmpty()){
                ans[i]=0;
            }
            else{
                ans[i]=list.get(st.peek());
            }
            st.push(i);
        }




        return ans;
        }
}
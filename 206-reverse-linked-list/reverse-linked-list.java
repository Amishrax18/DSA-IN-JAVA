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
    public ListNode reverseList(ListNode head) {
        // ListNode prev=null;
        // ListNode curr=head;

        // while(curr!=null){
        //     ListNode forward=curr.next;

        //     curr.next=prev;
        //     prev=curr;
        //     curr=forward;
        // }
        // return prev;
        Deque<ListNode> st=new ArrayDeque<>();
        ListNode temp=head;
        ListNode prev=null;
        while(temp!=null){
            st.push(temp);
            temp=temp.next;
        } 
        if(st.isEmpty()) return null;
        ListNode newHead=st.pop();
        ListNode curr=newHead;;
        while(!st.isEmpty()){
            curr.next=st.pop();
            curr=curr.next;
            
        }
        curr.next=null;
        return newHead;
    }
}
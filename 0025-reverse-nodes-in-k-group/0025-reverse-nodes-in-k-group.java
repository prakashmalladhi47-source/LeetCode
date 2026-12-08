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
    public ListNode reverseKGroup(ListNode head, int k) {
        if(head == null || k<=1) return head;
        ListNode x = null;
        ListNode temp = head;
        ListNode y= head;
        Stack<ListNode> st = new Stack<>();
        while(temp!=null){
            for(int i=1; i<=k; i++){
                if(temp==null){
                    x.next = y;
                    return head;
                }
                st.push(temp);
                temp = temp.next;
            }
            while(!st.empty()){
                if(x == null){
                    x = st.peek();
                    head = x;
                }
                else{
                    x.next = st.peek();
                    x = x.next;
                }
                st.pop();
            }
                y = temp;
        }
            x.next = null;
            return head;
    }
}
/*
// Definition for a Node.
class Node {
    public int val;
    public Node prev;
    public Node next;
    public Node child;
};
*/

class Solution {
    public Node flatten(Node head) {
        Node curr = head;
        while(curr!=null){
            if(curr.child!=null){
                Node currNext = curr.next;
                curr.next = flatten(curr.child);
                curr.next.prev = curr;
                curr.child = null;
                Node last = curr.next;

                while(last.next!=null) last = last.next;

                if(currNext!=null){
                    last.next = currNext;
                    currNext.prev = last;
                } 
            }
            curr = curr.next;
        }
        return head;
    }
}
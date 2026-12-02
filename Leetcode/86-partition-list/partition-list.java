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
    public ListNode partition(ListNode head, int x) {
        
        if(head == null) return null;
        ListNode currNode = head;

        ListNode lHead = new ListNode(-1);
        ListNode gHead = new ListNode(-1);

        ListNode l = lHead;
        ListNode g = gHead;

        while(currNode != null){
            if(currNode.val<x){
                l.next = currNode;
                l = l.next;
            }else{
                g.next = currNode;
                g = g.next;
            }
            currNode = currNode.next;
        }

        g.next = null;
        l.next = gHead.next;

        return lHead.next;
    }
}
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
        if(head == null || head.next == null){
            return head;
        }
        ListNode smallerDummy = new ListNode(0);
        ListNode biggerDummy = new ListNode(0);

        ListNode smaller = smallerDummy;
        ListNode bigger = biggerDummy;
        ListNode curr = head;
        while(curr!=null){
            ListNode temp = curr.next;

            if(curr.val < x){
                smaller.next = curr;
                smaller = smaller.next;
            }
            else{
                bigger.next = curr;
                bigger = bigger.next;
            }
            curr = temp;
        }
        smaller.next = biggerDummy.next;
        bigger.next = null;
        return smallerDummy.next;
    }
}
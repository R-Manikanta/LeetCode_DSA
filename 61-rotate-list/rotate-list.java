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
    public ListNode rotateRight(ListNode head, int k) {
        if(head == null || k == 0 || head.next == null){
            return head;
        }
        int length = 0;
        int count = 0;
        ListNode curr = head;
        ListNode prev = null;
        ListNode temp = null;
        while(curr.next!=null){
            length++;
            prev = curr;
            curr = curr.next;
        }
        int rotateTimes = k % (length + 1);
        int p = (length + 1) - rotateTimes;
        if(rotateTimes == 0){
            return head;
        }
        curr = head;
        prev = null;
        while(curr.next!=null){
            count++;
            if(count<=p){
                prev = curr;
                temp = prev.next;
            }
            curr = curr.next;
        }
        prev.next = curr.next;
        curr.next = head;
        return temp;
    }
}
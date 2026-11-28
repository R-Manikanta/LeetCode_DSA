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
    public boolean isPalindrome(ListNode head) {
        if(head == null || head.next == null){
            return true;
        }
        boolean flag = true;
        ListNode slow = head;
        ListNode fast = head;
        ListNode prev, curr, temp, second_half;

        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }

        curr = slow;
        prev = null;

        while(curr!=null){
            temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        }
        second_half = prev;
        while(prev!=null){
            if(head.val != prev.val){
                flag = false;
            }
            head = head.next;
            prev = prev.next;
        }
        curr = second_half;
        prev = null;
        while(curr!=null){
            temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        }
        return flag;
    }
}
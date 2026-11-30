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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if(head == null || head.next == null || (left == right)){
            return head;
        }
        ListNode dummy = new ListNode(0,head);
        ListNode curr = head;
        ListNode prev = dummy;
        ListNode tail1=null, tail2=null;
        ListNode beforetail1 = null, aftertail2=null;
        int position = 1;
        while(curr!=null){
            if(position == left){
                tail1 = curr;
                beforetail1 = prev;
            }
            if(position == right){
                tail2 = curr;
                aftertail2 = curr.next;
                break;
            }
            prev = curr;
            curr = curr.next;
            position++;
        }
        ListNode stop = aftertail2;
        while(tail1!=stop){
            ListNode temp = tail1.next;
            tail1.next = aftertail2;
            aftertail2 = tail1;
            tail1 = temp;
        }
        beforetail1.next = aftertail2;
        return dummy.next;
    }
}
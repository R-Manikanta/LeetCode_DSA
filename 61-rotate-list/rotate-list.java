class Solution {
    public ListNode rotateRight(ListNode head, int k) {

        if (head == null || head.next == null || k == 0) {
            return head;
        }

        int length = 1;
        ListNode tail = head;

        // Calculate length and find tail
        while (tail.next != null) {
            length++;
            tail = tail.next;
        }

        int rotateTimes = k % length;

        if (rotateTimes == 0) {
            return head;
        }

        int newTailPosition = length - rotateTimes;

        ListNode newTail = head;

        // Find the new tail
        for (int i = 1; i < newTailPosition; i++) {
            newTail = newTail.next;
        }

        ListNode newHead = newTail.next;

        // Break the list at the rotation point
        newTail.next = null;

        // Connect the old tail to the old head
        tail.next = head;

        return newHead;
    }
}
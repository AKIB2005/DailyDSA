class Solution {
    public ListNode swapPairs(ListNode head) {
        // Dummy node simplifies swapping at the head of the list
        ListNode dummy = new ListNode(0, head);
        ListNode prev = dummy;

        // Ensure there are at least two nodes left to swap
        while (prev.next != null && prev.next.next != null) {
            ListNode first = prev.next;
            ListNode second = prev.next.next;

            // Rewire pointers to swap first and second
            first.next = second.next;
            second.next = first;
            prev.next = second;

            // Move prev forward by two nodes for the next pair
            prev = first;
        }

        return dummy.next;
    }
}

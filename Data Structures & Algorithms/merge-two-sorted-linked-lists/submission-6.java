class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        // 1. Create a dummy node to simplify attaching the first real node
        ListNode dummy = new ListNode(-1);
        ListNode curr = dummy;

        // 2. Compare nodes while both lists still have elements
        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                curr.next = list1;
                list1 = list1.next;
            } else {
                curr.next = list2;
                list2 = list2.next;
            }
            curr = curr.next; // Advance the merged list pointer
        }

        // 3. Attach whichever list still has remaining nodes
        if (list1 != null) {
            curr.next = list1;
        } else {
            curr.next = list2;
        }

        return dummy.next; // Return the actual head (skipping the dummy node)
    }
}

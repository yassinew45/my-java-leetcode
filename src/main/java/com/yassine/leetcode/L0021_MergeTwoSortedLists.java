package com.yassine.leetcode;

// Difficulty: Easy
public class L0021_MergeTwoSortedLists {

    public static class ListNode {
        int val;
        ListNode next;

        ListNode() {}

        ListNode(int val) {
            this.val = val;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        // A placeholder node makes attaching the merged head easier.
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        // Attach the smaller available node until one list is exhausted.
        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                tail.next = list1;
                list1 = list1.next;
            } else {
                tail.next = list2;
                list2 = list2.next;
            }

            tail = tail.next;
        }

        // Only one list can contain remaining nodes.
        if (list1 != null) {
            tail.next = list1;
        }
        if (list2 != null) {
            tail.next = list2;
        }

        // The placeholder is not part of the merged result.
        return dummy.next;
    }

    /*
     * Suggested optimal solution:
     *
     * public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
     *     // If a list is empty, no merge work is needed.
     *     if (list1 == null) {
     *         return list2;
     *     }
     *     if (list2 == null) {
     *         return list1;
     *     }
     *
     *     // Compare heads and recursively merge the rest of the smaller node's list.
     *     if (list1.val <= list2.val) {
     *         list1.next = mergeTwoLists(list1.next, list2);
     *         return list1;
     *     }
     *
     *     list2.next = mergeTwoLists(list1, list2.next);
     *     return list2;
     * }
     */
}

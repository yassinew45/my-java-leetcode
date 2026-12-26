package com.yassine.leetcode;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class L0021_MergeTwoSortedListsTest {

    private final L0021_MergeTwoSortedLists solution =
            new L0021_MergeTwoSortedLists();

    @Test
    void mergesTwoSortedLists() {
        L0021_MergeTwoSortedLists.ListNode list1 =
                new L0021_MergeTwoSortedLists.ListNode(
                        1,
                        new L0021_MergeTwoSortedLists.ListNode(
                                2,
                                new L0021_MergeTwoSortedLists.ListNode(4)
                        )
                );
        L0021_MergeTwoSortedLists.ListNode list2 =
                new L0021_MergeTwoSortedLists.ListNode(
                        1,
                        new L0021_MergeTwoSortedLists.ListNode(
                                3,
                                new L0021_MergeTwoSortedLists.ListNode(4)
                        )
                );

        L0021_MergeTwoSortedLists.ListNode actual =
                solution.mergeTwoLists(list1, list2);

        assertEquals("1 -> 1 -> 2 -> 3 -> 4 -> 4", linkedListToString(actual));
    }

    @Test
    void handlesEmptyLists() {
        L0021_MergeTwoSortedLists.ListNode actual =
                solution.mergeTwoLists(null, null);

        assertEquals("", linkedListToString(actual));
    }

    private String linkedListToString(L0021_MergeTwoSortedLists.ListNode head) {
        StringBuilder values = new StringBuilder();

        while (head != null) {
            if (!values.isEmpty()) {
                values.append(" -> ");
            }
            values.append(head.val);
            head = head.next;
        }

        return values.toString();
    }
}

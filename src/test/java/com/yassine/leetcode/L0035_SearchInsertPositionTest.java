package com.yassine.leetcode;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class L0035_SearchInsertPositionTest {

    private final L0035_SearchInsertPosition solution =
            new L0035_SearchInsertPosition();

    @Test
    void insertsInsideArray() {
        int actual = solution.searchInsert(new int[]{1, 3, 5, 6}, 5);

        assertEquals(2, actual);
    }

    @Test
    void insertsAtBeginning() {
        int actual = solution.searchInsert(new int[]{1, 3, 5, 6}, 0);

        assertEquals(0, actual);
    }

    @Test
    void insertsAtEnd() {
        int actual = solution.searchInsert(new int[]{1, 3, 5, 6}, 7);

        assertEquals(4, actual);
    }
}

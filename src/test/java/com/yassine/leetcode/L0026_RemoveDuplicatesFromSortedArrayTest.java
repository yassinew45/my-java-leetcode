package com.yassine.leetcode;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;

import org.junit.jupiter.api.Test;

class L0026_RemoveDuplicatesFromSortedArrayTest {

    private final L0026_RemoveDuplicatesFromSortedArray solution =
            new L0026_RemoveDuplicatesFromSortedArray();

    @Test
    void removesDuplicatesFromSortedArray() {
        int[] nums = {1, 1, 2};

        int actual = solution.removeDuplicates(nums);

        assertEquals(2, actual);
        assertArrayEquals(new int[]{1, 2}, Arrays.copyOf(nums, actual));
    }

    @Test
    void removesAllDuplicateValues() {
        int[] nums = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};

        int actual = solution.removeDuplicates(nums);

        assertEquals(5, actual);
        assertArrayEquals(new int[]{0, 1, 2, 3, 4}, Arrays.copyOf(nums, actual));
    }

    @Test
    void handlesEmptyArray() {
        int[] nums = {};

        int actual = solution.removeDuplicates(nums);

        assertEquals(0, actual);
    }
}

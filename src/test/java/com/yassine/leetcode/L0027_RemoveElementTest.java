package com.yassine.leetcode;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

class L0027_RemoveElementTest {

    private final L0027_RemoveElement solution = new L0027_RemoveElement();

    @Test
    void removesAllMatchingElementsFromFirstExample() {
        int[] nums = {3, 2, 2, 3};

        int length = solution.removeElement(nums, 3);

        assertEquals(2, length);
        assertArrayEquals(new int[]{2, 2}, Arrays.copyOf(nums, length));
    }

    @Test
    void removesAllMatchingElementsFromSecondExample() {
        int[] nums = {0, 1, 2, 2, 3, 0, 4, 2};

        int length = solution.removeElement(nums, 2);

        assertEquals(5, length);
        assertArrayEquals(new int[]{0, 1, 3, 0, 4}, Arrays.copyOf(nums, length));
    }
}

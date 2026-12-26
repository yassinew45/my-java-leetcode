package com.yassine.leetcode;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class L0001_TwoSumTest {

    private final L0001_TwoSum solution = new L0001_TwoSum();

    @Test
    void returnsIndexesForFirstExample() {
        int[] actual = solution.twoSum(new int[]{2, 7, 11, 15}, 9);

        assertArrayEquals(new int[]{0, 1}, actual);
    }

    @Test
    void returnsIndexesForSecondExample() {
        int[] actual = solution.twoSum(new int[]{3, 2, 4}, 6);

        assertArrayEquals(new int[]{1, 2}, actual);
    }

    @Test
    void returnsIndexesForDuplicateValues() {
        int[] actual = solution.twoSum(new int[]{3, 3}, 6);

        assertArrayEquals(new int[]{0, 1}, actual);
    }
}

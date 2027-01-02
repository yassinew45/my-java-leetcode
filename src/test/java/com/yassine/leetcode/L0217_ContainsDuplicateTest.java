package com.yassine.leetcode;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class L0217_ContainsDuplicateTest {

    private final L0217_ContainsDuplicate solution = new L0217_ContainsDuplicate();

    @Test
    void returnsTrueWhenArrayContainsDuplicate() {
        boolean actual = solution.containsDuplicate(new int[]{1, 2, 3, 1});

        assertEquals(true, actual);
    }

    @Test
    void returnsFalseWhenArrayHasNoDuplicates() {
        boolean actual = solution.containsDuplicate(new int[]{1, 2, 3, 4});

        assertEquals(false, actual);
    }

    @Test
    void returnsTrueForRepeatedValues() {
        boolean actual = solution.containsDuplicate(new int[]{1, 1, 1, 3, 3, 4, 3, 2, 4, 2});

        assertEquals(true, actual);
    }
}

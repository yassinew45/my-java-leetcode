package com.yassine.leetcode;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class L0414_ThirdMaximumNumberTest {

    private final L0414_ThirdMaximumNumber solution = new L0414_ThirdMaximumNumber();

    @Test
    void returnsThirdDistinctMaximum() {
        int actual = solution.thirdMax(new int[]{3, 2, 1});

        assertEquals(1, actual);
    }

    @Test
    void returnsMaximumWhenFewerThanThreeDistinctValuesExist() {
        int actual = solution.thirdMax(new int[]{1, 2});

        assertEquals(2, actual);
    }

    @Test
    void ignoresDuplicatesWhenFindingThirdMaximum() {
        int actual = solution.thirdMax(new int[]{2, 2, 3, 1});

        assertEquals(1, actual);
    }

    @Test
    void handlesNegativeValues() {
        int actual = solution.thirdMax(new int[]{-1, -2, -3});

        assertEquals(-3, actual);
    }
}

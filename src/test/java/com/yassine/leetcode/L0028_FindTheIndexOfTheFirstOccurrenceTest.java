package com.yassine.leetcode;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class L0028_FindTheIndexOfTheFirstOccurrenceTest {

    private final L0028_FindTheIndexOfTheFirstOccurrence solution =
            new L0028_FindTheIndexOfTheFirstOccurrence();

    @Test
    void findsNeedleInHaystack() {
        int actual = solution.strStr("sadbutsad", "sad");

        assertEquals(0, actual);
    }

    @Test
    void returnsNotFoundIndex() {
        int actual = solution.strStr("leetcode", "leeto");

        assertEquals(-1, actual);
    }

    @Test
    void findsLaterOccurrence() {
        int actual = solution.strStr("hello", "ll");

        assertEquals(2, actual);
    }
}

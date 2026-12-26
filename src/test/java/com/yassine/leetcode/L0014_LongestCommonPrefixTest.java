package com.yassine.leetcode;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class L0014_LongestCommonPrefixTest {

    private final L0014_LongestCommonPrefix solution = new L0014_LongestCommonPrefix();

    @Test
    void findsCommonPrefixWhenPresent() {
        String actual = solution.longestCommonPrefix(
                new String[]{"flower", "flow", "flight"});

        assertEquals("fl", actual);
    }

    @Test
    void returnsEmptyPrefixWhenNoCommonPrefixExists() {
        String actual = solution.longestCommonPrefix(
                new String[]{"dog", "racecar", "car"});

        assertEquals("", actual);
    }

    @Test
    void returnsEmptyPrefixForEmptyArray() {
        String actual = solution.longestCommonPrefix(new String[]{});

        assertEquals("", actual);
    }
}

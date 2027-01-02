package com.yassine.leetcode;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class L0242_ValidAnagramTest {

    private final L0242_ValidAnagram solution = new L0242_ValidAnagram();

    @Test
    void returnsTrueForAnagrams() {
        boolean actual = solution.isAnagram("anagram", "nagaram");

        assertEquals(true, actual);
    }

    @Test
    void returnsFalseForDifferentLetterFrequencies() {
        boolean actual = solution.isAnagram("rat", "car");

        assertEquals(false, actual);
    }

    @Test
    void returnsFalseWhenLengthsDiffer() {
        boolean actual = solution.isAnagram("a", "ab");

        assertEquals(false, actual);
    }
}

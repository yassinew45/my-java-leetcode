package com.yassine.leetcode;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class L0058_LengthOfLastWordTest {

    private final L0058_LengthOfLastWord solution = new L0058_LengthOfLastWord();

    @Test
    void returnsLengthOfLastWordWithTrailingSpaces() {
        int actual = solution.lengthOfLastWord("Hello World  ");

        assertEquals(5, actual);
    }

    @Test
    void returnsLengthOfLastWordWithLeadingAndRepeatedSpaces() {
        int actual = solution.lengthOfLastWord("   fly me   to   the moon  ");

        assertEquals(4, actual);
    }

    @Test
    void returnsLengthWhenStringContainsOneWord() {
        int actual = solution.lengthOfLastWord("luffy");

        assertEquals(5, actual);
    }
}

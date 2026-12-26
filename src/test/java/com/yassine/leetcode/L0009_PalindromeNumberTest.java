package com.yassine.leetcode;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class L0009_PalindromeNumberTest {

    private final L0009_PalindromeNumber solution = new L0009_PalindromeNumber();

    @Test
    void returnsTrueForPalindrome() {
        boolean actual = solution.isPalindrome(121);

        assertEquals(true, actual);
    }

    @Test
    void returnsFalseForNegativeNumber() {
        boolean actual = solution.isPalindrome(-121);

        assertEquals(false, actual);
    }

    @Test
    void returnsFalseForTrailingZero() {
        boolean actual = solution.isPalindrome(10);

        assertEquals(false, actual);
    }
}

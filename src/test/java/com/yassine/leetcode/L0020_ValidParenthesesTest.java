package com.yassine.leetcode;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class L0020_ValidParenthesesTest {

    private final L0020_ValidParentheses solution = new L0020_ValidParentheses();

    @Test
    void acceptsValidParentheses() {
        boolean actual = solution.isValid("()");

        assertEquals(true, actual);
    }

    @Test
    void acceptsMixedValidBrackets() {
        boolean actual = solution.isValid("()[]{}");

        assertEquals(true, actual);
    }

    @Test
    void rejectsMismatchedBrackets() {
        boolean actual = solution.isValid("(]");

        assertEquals(false, actual);
    }
}

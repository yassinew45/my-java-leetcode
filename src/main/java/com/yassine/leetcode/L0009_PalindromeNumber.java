package com.yassine.leetcode;

// Difficulty: Easy
public class L0009_PalindromeNumber {

    public boolean isPalindrome(int x) {
        if (x < 0) {
            return false;
        }

        String numberText = String.valueOf(x);
        int length = numberText.length();

        for (int i = 0; i < length / 2; i++) {
            if (numberText.charAt(i) != numberText.charAt(length - i - 1)) {
                return false;
            }
        }

        return true;
    }
}

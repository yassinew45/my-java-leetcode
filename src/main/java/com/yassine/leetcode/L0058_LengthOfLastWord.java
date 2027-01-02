package com.yassine.leetcode;

// Difficulty: Easy
public class L0058_LengthOfLastWord {

    public int lengthOfLastWord(String s) {
        String trimmedString = s.trim();
        int lastSpaceIndex = trimmedString.lastIndexOf(' ');

        return trimmedString.substring(lastSpaceIndex + 1).length();
    }

    /*
     * Suggested optimal solution:
     *
     * public int lengthOfLastWord(String s) {
     *     int index = s.length() - 1;
     *
     *     // Skip trailing spaces before counting the final word.
     *     while (index >= 0 && s.charAt(index) == ' ') {
     *         index--;
     *     }
     *
     *     int wordLength = 0;
     *
     *     // Count characters until the start of the string or a space.
     *     while (index >= 0 && s.charAt(index) != ' ') {
     *         wordLength++;
     *         index--;
     *     }
     *
     *     return wordLength;
     * }
     */
}

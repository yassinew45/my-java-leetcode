package com.yassine.leetcode;

// Difficulty: Easy
public class L0014_LongestCommonPrefix {

    public String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) {
            return "";
        }

        String firstWord = strs[0];
        StringBuilder commonPrefix = new StringBuilder();

        for (int characterIndex = 0; characterIndex < firstWord.length(); characterIndex++) {
            char currentCharacter = firstWord.charAt(characterIndex);
            int wordIndex = 1;

            for (; wordIndex < strs.length; wordIndex++) {
                String currentWord = strs[wordIndex];

                // Stop if the word is too short or the characters do not match.
                if (currentWord == null
                        || currentWord.length() <= characterIndex
                        || currentCharacter != currentWord.charAt(characterIndex)) {
                    break;
                }
            }

            if (wordIndex == strs.length) {
                commonPrefix.append(currentCharacter);
            } else {
                break;
            }
        }

        return commonPrefix.toString();
    }

    /*
     * Suggested optimal solution:
     *
     * public String longestCommonPrefix(String[] strs) {
     *     if (strs == null || strs.length == 0) {
     *         return "";
     *     }
     *
     *     // Start by assuming the first word is the entire prefix.
     *     String prefix = strs[0];
     *     for (int i = 1; i < strs.length; i++) {
     *         // Remove characters until the prefix starts the current word.
     *         while (strs[i].indexOf(prefix) != 0) {
     *             prefix = prefix.substring(0, prefix.length() - 1);
     *
     *             // No characters remain, so no common prefix exists.
     *             if (prefix.isEmpty()) {
     *                 return "";
     *             }
     *         }
     *     }
     *
     *     return prefix;
     * }
     */
}

package com.yassine.leetcode;

import java.util.HashMap;
import java.util.Map;

// Difficulty: Easy
public class L0387_FirstUniqueCharacterInAString {

    public int firstUniqChar(String s) {
        if (s.length() == 1) {
            return 0;
        }

        Map<Character, Integer> frequencyByCharacter = new HashMap<>();

        // Count how many times each character occurs.
        for (int characterIndex = 0; characterIndex < s.length(); characterIndex++) {
            frequencyByCharacter.merge(s.charAt(characterIndex), 1, Integer::sum);
        }

        // Return the index of the first character that occurs exactly once.
        for (int characterIndex = 0; characterIndex < s.length(); characterIndex++) {
            if (frequencyByCharacter.get(s.charAt(characterIndex)) == 1) {
                return characterIndex;
            }
        }

        return -1;
    }

    /*
     * Suggested optimal solution:
     *
     * public int firstUniqChar(String s) {
     *     // The input contains lowercase English letters, so 26 counters are enough.
     *     int[] frequencyByLetter = new int[26];
     *
     *     // Count each letter using its offset from 'a'.
     *     for (int i = 0; i < s.length(); i++) {
     *         frequencyByLetter[s.charAt(i) - 'a']++;
     *     }
     *
     *     // Scan in input order to find the first letter counted exactly once.
     *     for (int i = 0; i < s.length(); i++) {
     *         if (frequencyByLetter[s.charAt(i) - 'a'] == 1) {
     *             return i;
     *         }
     *     }
     *
     *     return -1;
     * }
     */
}

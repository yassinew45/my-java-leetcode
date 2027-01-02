package com.yassine.leetcode;

// Difficulty: Easy
public class L0242_ValidAnagram {

    public boolean isAnagram(String s, String t) {
        if (s.equals(t)) {
            return true;
        }
        if (s.length() != t.length()) {
            return false;
        }

        // Index 0 stores the count for 'a', index 1 for 'b', and so on.
        int[] frequencyByLetter = new int[26];

        for (int i = 0; i < s.length(); i++) {
            frequencyByLetter[s.charAt(i) - 'a']++;
        }

        // Subtract each letter in t; a negative count means t has an extra letter.
        for (int i = 0; i < t.length(); i++) {
            int letterIndex = t.charAt(i) - 'a';
            frequencyByLetter[letterIndex]--;

            if (frequencyByLetter[letterIndex] < 0) {
                return false;
            }
        }

        return true;
    }

    /*
     * Suggested optimal solution:
     *
     * public boolean isAnagram(String s, String t) {
     *     if (s.length() != t.length()) {
     *         return false;
     *     }
     *
     *     // Matching letters cancel out as one string is counted and the other decremented.
     *     int[] frequencyByLetter = new int[26];
     *     for (int i = 0; i < s.length(); i++) {
     *         frequencyByLetter[s.charAt(i) - 'a']++;
     *         frequencyByLetter[t.charAt(i) - 'a']--;
     *     }
     *
     *     // Anagrams leave every letter count at zero.
     *     for (int frequency : frequencyByLetter) {
     *         if (frequency != 0) {
     *             return false;
     *         }
     *     }
     *
     *     return true;
     * }
     */
}

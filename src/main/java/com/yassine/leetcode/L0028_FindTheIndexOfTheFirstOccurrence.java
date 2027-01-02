package com.yassine.leetcode;

// Difficulty: Easy
public class L0028_FindTheIndexOfTheFirstOccurrence {

    public int strStr(String haystack, String needle) {
        // return haystack.indexOf(needle);
        int haystackLength = haystack.length();
        int needleLength = needle.length();

        for (int startIndex = 0; startIndex < haystackLength; startIndex++) {
            int needleIndex = 0;
            int matchingCharacters = 0;
            int readIndex = startIndex;

            while (readIndex < haystackLength
                    && needleIndex < needleLength
                    && haystack.charAt(readIndex) == needle.charAt(needleIndex)) {
                readIndex++;
                matchingCharacters++;
                needleIndex++;
            }

            if (matchingCharacters == needleLength) {
                return startIndex;
            }
        }

        return -1;
    }

    /*
     * Suggested optimal solution:
     *
     * public int strStr(String haystack, String needle) {
     *     if (needle.isEmpty()) {
     *         return 0;
     *     }
     *
     *     // Build the LPS table: for each needle position, the longest proper
     *     // prefix that is also a suffix tells us where to resume matching.
     *     int[] longestPrefixSuffix = new int[needle.length()];
     *     int matchedLength = 0;
     *
     *     for (int i = 1; i < needle.length(); ) {
     *         if (needle.charAt(i) == needle.charAt(matchedLength)) {
     *             matchedLength++;
     *             longestPrefixSuffix[i] = matchedLength;
     *             i++;
     *         } else if (matchedLength > 0) {
     *             matchedLength = longestPrefixSuffix[matchedLength - 1];
     *         } else {
     *             longestPrefixSuffix[i] = 0;
     *             i++;
     *         }
     *     }
     *
     *     // Scan haystack once, resuming through the LPS table after mismatches.
     *     int haystackIndex = 0;
     *     int needleIndex = 0;
     *
     *     while (haystackIndex < haystack.length()) {
     *         if (haystack.charAt(haystackIndex) == needle.charAt(needleIndex)) {
     *             haystackIndex++;
     *             needleIndex++;
     *
     *             if (needleIndex == needle.length()) {
     *                 return haystackIndex - needleIndex;
     *             }
     *         } else if (needleIndex > 0) {
     *             needleIndex = longestPrefixSuffix[needleIndex - 1];
     *         } else {
     *             haystackIndex++;
     *         }
     *     }
     *
     *     return -1;
     * }
     */
}

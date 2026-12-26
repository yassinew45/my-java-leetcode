package com.yassine.leetcode;

// Difficulty: Easy
public class L0026_RemoveDuplicatesFromSortedArray {

    public int removeDuplicates(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }

        int writeIndex = 0;
        int readIndex = 1;

        while (readIndex < nums.length) {
            if (nums[writeIndex] == nums[readIndex]) {
                // Skip this duplicate.
                readIndex++;
            } else {
                // Copy the next unique value to the front of the array.
                nums[++writeIndex] = nums[readIndex++];
            }
        }

        // The write index points to the last retained value.
        return writeIndex + 1;
    }

    /*
     * Suggested optimal solution:
     *
     * public int removeDuplicates(int[] nums) {
     *     if (nums.length == 0) {
     *         return 0;
     *     }
     *
     *     int uniqueCount = 1;
     *
     *     // Read every value after the first and copy only unique values.
     *     for (int readIndex = 1; readIndex < nums.length; readIndex++) {
     *         if (nums[readIndex] != nums[readIndex - 1]) {
     *             nums[uniqueCount] = nums[readIndex];
     *             uniqueCount++;
     *         }
     *     }
     *
     *     return uniqueCount;
     * }
     */
}

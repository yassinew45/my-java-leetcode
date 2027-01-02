package com.yassine.leetcode;

// Difficulty: Easy
public class L0035_SearchInsertPosition {

    public int searchInsert(int[] nums, int target) {
        int insertionIndex;

        for (insertionIndex = 0; insertionIndex < nums.length; insertionIndex++) {
            if (target <= nums[insertionIndex]) {
                break;
            }
        }

        return insertionIndex;
    }

    /*
     * Suggested optimal solution:
     *
     * public int searchInsert(int[] nums, int target) {
     *     int low = 0;
     *     int high = nums.length;
     *
     *     // Find the first position whose value is greater than or equal to target.
     *     while (low < high) {
     *         int middle = low + (high - low) / 2;
     *
     *         if (nums[middle] < target) {
     *             low = middle + 1;
     *         } else {
     *             high = middle;
     *         }
     *     }
     *
     *     return low;
     * }
     */
}

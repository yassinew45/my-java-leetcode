package com.yassine.leetcode;

import java.util.HashSet;
import java.util.Set;

// Difficulty: Easy
public class L0217_ContainsDuplicate {

    public boolean containsDuplicate(int[] nums) {
        if (nums.length == 1) {
            return false;
        }

        Set<Integer> seenValues = new HashSet<>();

        // A value already in the set has appeared earlier in the array.
        for (int i = 0; i < nums.length; i++) {
            if (!seenValues.add(nums[i])) {
                return true;
            }
        }

        return false;
    }

    /*
     * Suggested optimal solution:
     *
     * public boolean containsDuplicate(int[] nums) {
     *     Set<Integer> seenValues = new java.util.HashSet<>();
     *
     *     // add returns false when this value is already present.
     *     for (int value : nums) {
     *         if (!seenValues.add(value)) {
     *             return true;
     *         }
     *     }
     *
     *     return false;
     * }
     */
}

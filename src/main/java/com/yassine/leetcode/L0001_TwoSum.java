package com.yassine.leetcode;

import java.util.HashMap;
import java.util.Map;

// Difficulty: Easy
public class L0001_TwoSum {

    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> indexByValue = new HashMap<>();

        for (int currentIndex = 0; currentIndex < nums.length; currentIndex++) {
            int currentNumber = nums[currentIndex];
            int complement = target - currentNumber;

            Integer complementIndex = indexByValue.get(complement);
            if (complementIndex != null) {
                return new int[]{complementIndex, currentIndex};
            }

            // Remember values already seen for later indexes.
            indexByValue.put(currentNumber, currentIndex);
        }

        return new int[]{};
    }

}
package com.yassine.leetcode;

import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Set;

// Difficulty: Easy
public class L0414_ThirdMaximumNumber {

    public int thirdMax(int[] nums) {
        // A set removes duplicates so each distinct value is considered once.
        Set<Integer> distinctValues = new HashSet<>();
        for (int number : nums) {
            distinctValues.add(number);
        }

        // Keep only the three largest distinct values in a min-heap.
        PriorityQueue<Integer> largestValues = new PriorityQueue<>();
        for (int value : distinctValues) {
            largestValues.offer(value);
            if (largestValues.size() > 3) {
                largestValues.poll();
            }
        }

        if (largestValues.size() == 3) {
            return largestValues.peek();
        }

        // If there are fewer than three distinct values, return the maximum.
        while (largestValues.size() > 1) {
            largestValues.poll();
        }
        return largestValues.peek();
    }

    /*
     * Alternative sorted-stream solution:
     *
     * public int thirdMax(int[] nums) {
     *     List<Integer> distinctValues = Arrays.stream(nums)
     *             .distinct()
     *             .boxed()
     *             .sorted(Comparator.reverseOrder())
     *             .toList();
     *
     *     // Return the third-largest distinct value, or the maximum if fewer than three exist.
     *     return distinctValues.size() >= 3 ? distinctValues.get(2) : distinctValues.get(0);
     * }
     *
     * Required imports: java.util.Arrays, java.util.Comparator, java.util.List
     */

    /*
     * Suggested optimal solution:
     *
     * public int thirdMax(int[] nums) {
     *     // long sentinels let Integer.MIN_VALUE be stored as a real maximum.
     *     long first = Long.MIN_VALUE;
     *     long second = Long.MIN_VALUE;
     *     long third = Long.MIN_VALUE;
     *
     *     for (int number : nums) {
     *         // Skip values already represented among the three largest.
     *         if (number == first || number == second || number == third) {
     *             continue;
     *         }
     *
     *         // Insert the value in descending order, shifting lower values down.
     *         if (number > first) {
     *             third = second;
     *             second = first;
     *             first = number;
     *         } else if (number > second) {
     *             third = second;
     *             second = number;
     *         } else if (number > third) {
     *             third = number;
     *         }
     *     }
     *
     *     // If there are fewer than three distinct values, return the maximum.
     *     return (int) (third == Long.MIN_VALUE ? first : third);
     * }
     */
}

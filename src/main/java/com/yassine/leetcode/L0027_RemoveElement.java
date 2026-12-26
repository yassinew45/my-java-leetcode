package com.yassine.leetcode;

// Difficulty: Easy
public class L0027_RemoveElement {

    public int removeElement(int[] nums, int val) {

        int writeIndex = 0;
        for(int readIndex=0; readIndex<nums.length; readIndex++) {
            if(nums[readIndex] != val) {
                nums[writeIndex] = nums[readIndex];
                writeIndex++;
            }
        }
        return writeIndex;
    }
}
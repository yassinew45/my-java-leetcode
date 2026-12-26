package com.yassine.leetcode;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class L0013_RomanToIntegerTest {

    private final L0013_RomanToInteger solution = new L0013_RomanToInteger();

    @Test
    void convertsThreeToThree() {
        int actual = solution.romanToInt("III");

        assertEquals(3, actual);
    }

    @Test
    void convertsLVIIIToFiftyEight() {
        int actual = solution.romanToInt("LVIII");

        assertEquals(58, actual);
    }

    @Test
    void convertsMCMXCIVToOneThousandNineHundredNinetyFour() {
        int actual = solution.romanToInt("MCMXCIV");

        assertEquals(1994, actual);
    }
}

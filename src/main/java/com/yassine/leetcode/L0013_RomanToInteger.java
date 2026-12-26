package com.yassine.leetcode;

// Difficulty: Easy
public class L0013_RomanToInteger {

    public int romanToInt(String romanNumeral) {
        if (romanNumeral == null || romanNumeral.isEmpty()) {
            return 0;
        }

        int total = 0;
        for (int i = 0; i < romanNumeral.length(); i++) {
            char currentSymbol = romanNumeral.charAt(i);

            if (currentSymbol == 'M') {
                total += 1000;
            } else if (currentSymbol == 'D') {
                total += 500;
            } else if (currentSymbol == 'C') {
                // C is subtracted when followed by D or M.
                if (i < romanNumeral.length() - 1
                        && "DM".indexOf(romanNumeral.charAt(i + 1)) > -1) {
                    total -= 100;
                } else {
                    total += 100;
                }
            } else if (currentSymbol == 'L') {
                total += 50;
            } else if (currentSymbol == 'X') {
                // X is subtracted when followed by L or C.
                if (i < romanNumeral.length() - 1
                        && "LC".indexOf(romanNumeral.charAt(i + 1)) > -1) {
                    total -= 10;
                } else {
                    total += 10;
                }
            } else if (currentSymbol == 'V') {
                total += 5;
            } else if (currentSymbol == 'I') {
                // I is subtracted when followed by V or X.
                if (i < romanNumeral.length() - 1
                        && "VX".indexOf(romanNumeral.charAt(i + 1)) > -1) {
                    total -= 1;
                } else {
                    total += 1;
                }
            }
        }

        return total;
    }

    /*
     * Suggested optimal solution:
     *
     * public int romanToInt(String romanNumeral) {
     *     if (romanNumeral == null || romanNumeral.isEmpty()) {
     *         return 0;
     *     }
     *
     *     // Store each Roman symbol's numeric value for lookup.
     *     java.util.Map<Character, Integer> values = java.util.Map.of(
     *             'I', 1,
     *             'V', 5,
     *             'X', 10,
     *             'L', 50,
     *             'C', 100,
     *             'D', 500,
     *             'M', 1000
     *     );
     *
     *     int total = 0;
     *     for (int i = 0; i < romanNumeral.length(); i++) {
     *         int currentValue = values.get(romanNumeral.charAt(i));
     *         // Use zero for the last symbol because it has no following symbol.
     *         int nextValue = i + 1 < romanNumeral.length()
     *                 ? values.get(romanNumeral.charAt(i + 1))
     *                 : 0;
     *
     *         // Subtract when a symbol is smaller than the one immediately after it.
     *         if (currentValue < nextValue) {
     *             total -= currentValue;
     *         } else {
     *             total += currentValue;
     *         }
     *     }
     *
     *     return total;
     * }
     */
}

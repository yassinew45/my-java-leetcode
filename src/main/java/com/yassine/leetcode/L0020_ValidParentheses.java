package com.yassine.leetcode;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;

// Difficulty: Easy
public class L0020_ValidParentheses {

    public boolean isValid(String s) {
        // An odd number of characters cannot form complete pairs.
        if (s.length() % 2 != 0) {
            return false;
        }

        Deque<Character> closingBracketStack = new ArrayDeque<>();
        Map<Character, Character> closingBracketByOpening = Map.of(
                '(', ')',
                '[', ']',
                '{', '}'
        );

        for (int i = 0; i < s.length(); i++) {
            char character = s.charAt(i);

            if ("([{".indexOf(character) > -1) {
                // Store the closing bracket expected for this opening bracket.
                closingBracketStack.push(closingBracketByOpening.get(character));
            } else if (")]}".indexOf(character) > -1
                    && (closingBracketStack.isEmpty()
                    || character != closingBracketStack.pop())) {
                // The closing bracket is either unmatched or does not match the top opening bracket.
                return false;
            }
        }

        // Every opening bracket must have found a matching closing bracket.
        return closingBracketStack.isEmpty();
    }

    /*
     * Suggested optimal solution:
     *
     * public boolean isValid(String s) {
     *     // Pairs only exist when the character count is even.
     *     if (s.length() % 2 != 0) {
     *         return false;
     *     }
     *
     *     java.util.Deque<Character> stack = new java.util.ArrayDeque<>();
     *     java.util.Map<Character, Character> openingBracketByClosing =
     *             java.util.Map.of(')', '(', ']', '[', '}', '{');
     *
     *     for (char character : s.toCharArray()) {
     *         if (openingBracketByClosing.containsKey(character)) {
     *             // A closing bracket must match the most recent opening bracket.
     *             if (stack.isEmpty()
     *                     || stack.pop() != openingBracketByClosing.get(character)) {
     *                 return false;
     *             }
     *         } else {
     *             // Opening brackets are added until a closing bracket arrives.
     *             stack.push(character);
     *         }
     *     }
     *
     *     // Any remaining opening brackets are unmatched.
     *     return stack.isEmpty();
     * }
     */
}

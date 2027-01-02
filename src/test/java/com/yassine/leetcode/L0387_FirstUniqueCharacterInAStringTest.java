package com.yassine.leetcode;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class L0387_FirstUniqueCharacterInAStringTest {

    private final L0387_FirstUniqueCharacterInAString solution =
            new L0387_FirstUniqueCharacterInAString();

    @Test
    void returnsFirstUniqueCharacterIndex() {
        int actual = solution.firstUniqChar("leetcode");

        assertEquals(0, actual);
    }

    @Test
    void returnsUniqueCharacterAfterRepeatedCharacters() {
        int actual = solution.firstUniqChar("loveleetcode");

        assertEquals(2, actual);
    }

    @Test
    void returnsNegativeOneWhenThereIsNoUniqueCharacter() {
        int actual = solution.firstUniqChar("aabb");

        assertEquals(-1, actual);
    }
}

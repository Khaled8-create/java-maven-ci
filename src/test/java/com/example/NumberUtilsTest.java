
package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NumberUtilsTest {

    private final NumberUtils utils = new NumberUtils();

    @Test
    void testEven() {
        assertTrue(utils.isEven(8));
    }

    @Test
    void testOdd() {
        assertFalse(utils.isEven(7));
    }

    @Test
    void testMax() {
        assertEquals(10, utils.max(5, 10));
    }
}

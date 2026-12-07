
package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TemperatureConverterTest {

    private final TemperatureConverter converter =
            new TemperatureConverter();

    @Test
    void testFahrenheit() {
        assertEquals(32.0, converter.toFahrenheit(0), 0.001);
    }

    @Test
    void testCelsius() {
        assertEquals(100.0, converter.toCelsius(212), 0.001);
    }
}

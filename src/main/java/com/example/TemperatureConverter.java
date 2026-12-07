
package com.example;

public class TemperatureConverter {

    public double toFahrenheit(double celsius) {
        return celsius * 9.0 / 5.0 + 32;
    }

    public double toCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5.0 / 9.0;
    }
}

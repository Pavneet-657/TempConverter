import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TemperatureConverterTest {

    private static final double TOLERANCE = 0.001;

    @Test
    void convertsFreezingPointToFahrenheit() {
        assertEquals(32.0,
                TemperatureConverter.convertCelsiusToFahrenheit(0.0),
                TOLERANCE);
    }

    @Test
    void convertsBoilingPointToFahrenheit() {
        assertEquals(212.0,
                TemperatureConverter.convertCelsiusToFahrenheit(100.0),
                TOLERANCE);
    }

    @Test
    void convertsFreezingPointToCelsius() {
        assertEquals(0.0,
                TemperatureConverter.convertFahrenheitToCelsius(32.0),
                TOLERANCE);
    }

    @Test
    void convertsBoilingPointToCelsius() {
        assertEquals(100.0,
                TemperatureConverter.convertFahrenheitToCelsius(212.0),
                TOLERANCE);
    }

    @Test
    void convertsFreezingPointToKelvin() {
        assertEquals(273.15,
                TemperatureConverter.convertCelsiusToKelvin(0.0),
                TOLERANCE);
    }

    @Test
    void convertsNormalTemperatureToKelvin() {
        assertEquals(298.15,
                TemperatureConverter.convertCelsiusToKelvin(25.0),
                TOLERANCE);
    }

    // Additional edge-case tests for bonus marks

    @Test
    void convertsNegativeCelsiusToFahrenheit() {
        assertEquals(-40.0,
                TemperatureConverter.convertCelsiusToFahrenheit(-40.0),
                TOLERANCE);
    }

    @Test
    void convertsNegativeFahrenheitToCelsius() {
        assertEquals(-40.0,
                TemperatureConverter.convertFahrenheitToCelsius(-40.0),
                TOLERANCE);
    }

    @Test
    void convertsAbsoluteZeroToKelvin() {
        assertEquals(0.0,
                TemperatureConverter.convertCelsiusToKelvin(-273.15),
                TOLERANCE);
    }
}



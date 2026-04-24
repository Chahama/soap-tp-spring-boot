package tn.tekup.soaptp.temperature.service;

import org.springframework.stereotype.Service;

@Service
public class TemperatureService {

    public double celsiusToFahrenheit(double celsius) {
        double fahrenheit = celsius * 9.0 / 5.0 + 32;
        System.out.printf("🌡️ %.2f°C = %.2f°F%n", celsius, fahrenheit);
        return fahrenheit;
    }

    public double fahrenheitToCelsius(double fahrenheit) {
        double celsius = (fahrenheit - 32) * 5.0 / 9.0;
        System.out.printf("🌡️ %.2f°F = %.2f°C%n", fahrenheit, celsius);
        return celsius;
    }

    public double celsiusToKelvin(double celsius) {
        double kelvin = celsius + 273.15;
        System.out.printf("🌡️ %.2f°C = %.2fK%n", celsius, kelvin);
        return kelvin;
    }
}
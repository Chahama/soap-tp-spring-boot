package tn.tekup.soaptp.calculator.service;

import org.springframework.stereotype.Service;

@Service
public class CalculatorService {

    public double add(double a, double b) {
        double result = a + b;
        System.out.printf("Add: %.2f + %.2f = %.2f%n", a, b, result);
        return result;
    }

    public double subtract(double a, double b) {
        double result = a - b;
        System.out.printf("Subtract: %.2f - %.2f = %.2f%n", a, b, result);
        return result;
    }

    public double multiply(double a, double b) {
        double result = a * b;
        System.out.printf("Multiply: %.2f * %.2f = %.2f%n", a, b, result);
        return result;
    }

    public double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Division par zéro impossible");
        }
        double result = a / b;
        System.out.printf("Divide: %.2f / %.2f = %.2f%n", a, b, result);
        return result;
    }

    // Exercice 1 : Modulo
    public double modulo(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Modulo par zéro impossible");
        }
        double result = a % b;
        System.out.printf("Modulo: %.2f %% %.2f = %.2f%n", a, b, result);
        return result;
    }

    // Exercice 2 : Power
    public double power(double a, double b) {
        double result = Math.pow(a, b);
        System.out.printf("Power: %.2f ^ %.2f = %.2f%n", a, b, result);
        return result;
    }
}
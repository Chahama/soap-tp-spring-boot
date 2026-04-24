package tn.tekup.soaptp.calculator.endpoint;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;
import org.springframework.ws.soap.SoapFaultException;
import tn.tekup.soaptp.calculator.service.CalculatorService;

@Endpoint
public class CalculatorEndpoint {

    private static final String NAMESPACE_URI = "http://tekup.tn/calculator";

    private final CalculatorService calculatorService;

    public CalculatorEndpoint(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
    }

    // ----- ADD -----
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "AddRequest")
    @ResponsePayload
    public CalculatorResponse add(@RequestPayload CalculatorRequest request) {
        CalculatorResponse response = new CalculatorResponse();
        response.setResult(calculatorService.add(request.getA(), request.getB()));
        return response;
    }

    // ----- SUBTRACT -----
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "SubtractRequest")
    @ResponsePayload
    public CalculatorResponse subtract(@RequestPayload CalculatorRequest request) {
        CalculatorResponse response = new CalculatorResponse();
        response.setResult(calculatorService.subtract(request.getA(), request.getB()));
        return response;
    }

    // ----- MULTIPLY -----
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "MultiplyRequest")
    @ResponsePayload
    public CalculatorResponse multiply(@RequestPayload CalculatorRequest request) {
        CalculatorResponse response = new CalculatorResponse();
        response.setResult(calculatorService.multiply(request.getA(), request.getB()));
        return response;
    }

    // ----- DIVIDE (avec gestion erreur) -----
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "DivideRequest")
    @ResponsePayload
    public CalculatorResponse divide(@RequestPayload CalculatorRequest request) {
        try {
            CalculatorResponse response = new CalculatorResponse();
            response.setResult(calculatorService.divide(request.getA(), request.getB()));
            return response;
        } catch (ArithmeticException e) {
            throw createSoapFault("DIVIDE_BY_ZERO", e.getMessage());
        }
    }

    // ----- MODULO (Exercice 1) -----
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "ModuloRequest")
    @ResponsePayload
    public CalculatorResponse modulo(@RequestPayload CalculatorRequest request) {
        try {
            CalculatorResponse response = new CalculatorResponse();
            response.setResult(calculatorService.modulo(request.getA(), request.getB()));
            return response;
        } catch (ArithmeticException e) {
            throw createSoapFault("MODULO_BY_ZERO", e.getMessage());
        }
    }

    // ----- POWER (Exercice 2) -----
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "PowerRequest")
    @ResponsePayload
    public CalculatorResponse power(@RequestPayload CalculatorRequest request) {
        CalculatorResponse response = new CalculatorResponse();
        response.setResult(calculatorService.power(request.getA(), request.getB()));
        return response;
    }

    // Build a SOAP fault using the available Spring-WS constructor.
    private SoapFaultException createSoapFault(String code, String message) {
        return new SoapFaultException(code + ": " + message);
    }
}

// ----- Classes de Requête/Réponse simplifiées -----



@XmlRootElement(name = "AddRequest", namespace = "http://tekup.tn/calculator")
@XmlAccessorType(XmlAccessType.FIELD)
class CalculatorRequest {
    @XmlElement(namespace = "http://tekup.tn/calculator")
    private double a;

    @XmlElement(namespace = "http://tekup.tn/calculator")
    private double b;

    // Getters et Setters
    public double getA() { return a; }
    public void setA(double a) { this.a = a; }
    public double getB() { return b; }
    public void setB(double b) { this.b = b; }
}

@XmlRootElement(name = "AddResponse", namespace = "http://tekup.tn/calculator")
@XmlAccessorType(XmlAccessType.FIELD)
class CalculatorResponse {
    @XmlElement(namespace = "http://tekup.tn/calculator")
    private double result;

    public double getResult() { return result; }
    public void setResult(double result) { this.result = result; }
}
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
    public AddResponse add(@RequestPayload AddRequest request) {
        AddResponse response = new AddResponse();
        response.setResult(calculatorService.add(request.getA(), request.getB()));
        return response;
    }

    // ----- SUBTRACT -----
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "SubtractRequest")
    @ResponsePayload
    public SubtractResponse subtract(@RequestPayload SubtractRequest request) {
        SubtractResponse response = new SubtractResponse();
        response.setResult(calculatorService.subtract(request.getA(), request.getB()));
        return response;
    }

    // ----- MULTIPLY -----
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "MultiplyRequest")
    @ResponsePayload
    public MultiplyResponse multiply(@RequestPayload MultiplyRequest request) {
        MultiplyResponse response = new MultiplyResponse();
        response.setResult(calculatorService.multiply(request.getA(), request.getB()));
        return response;
    }

    // ----- DIVIDE (avec gestion erreur) -----
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "DivideRequest")
    @ResponsePayload
    public DivideResponse divide(@RequestPayload DivideRequest request) {
        try {
            DivideResponse response = new DivideResponse();
            response.setResult(calculatorService.divide(request.getA(), request.getB()));
            return response;
        } catch (ArithmeticException e) {
            throw createSoapFault("DIVIDE_BY_ZERO", e.getMessage());
        }
    }

    // ----- MODULO (Exercice 1) -----
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "ModuloRequest")
    @ResponsePayload
    public ModuloResponse modulo(@RequestPayload ModuloRequest request) {
        try {
            ModuloResponse response = new ModuloResponse();
            response.setResult(calculatorService.modulo(request.getA(), request.getB()));
            return response;
        } catch (ArithmeticException e) {
            throw createSoapFault("MODULO_BY_ZERO", e.getMessage());
        }
    }

    // ----- POWER (Exercice 2) -----
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "PowerRequest")
    @ResponsePayload
    public PowerResponse power(@RequestPayload PowerRequest request) {
        PowerResponse response = new PowerResponse();
        response.setResult(calculatorService.power(request.getA(), request.getB()));
        return response;
    }

    // Build a SOAP fault using the available Spring-WS constructor.
    private SoapFaultException createSoapFault(String code, String message) {
        return new SoapFaultException(code + ": " + message);
    }
}

// ----- Classes JAXB alignées sur chaque root element -----
@XmlAccessorType(XmlAccessType.FIELD)
class BinaryOperands {
    @XmlElement(namespace = "http://tekup.tn/calculator")
    private double a;

    @XmlElement(namespace = "http://tekup.tn/calculator")
    private double b;

    public double getA() { return a; }
    public void setA(double a) { this.a = a; }
    public double getB() { return b; }
    public void setB(double b) { this.b = b; }
}

@XmlAccessorType(XmlAccessType.FIELD)
class OperationResult {
    @XmlElement(namespace = "http://tekup.tn/calculator")
    private double result;

    public double getResult() { return result; }
    public void setResult(double result) { this.result = result; }
}

@XmlRootElement(name = "AddRequest", namespace = "http://tekup.tn/calculator")
@XmlAccessorType(XmlAccessType.FIELD)
class AddRequest extends BinaryOperands {}

@XmlRootElement(name = "AddResponse", namespace = "http://tekup.tn/calculator")
@XmlAccessorType(XmlAccessType.FIELD)
class AddResponse extends OperationResult {}

@XmlRootElement(name = "SubtractRequest", namespace = "http://tekup.tn/calculator")
@XmlAccessorType(XmlAccessType.FIELD)
class SubtractRequest extends BinaryOperands {}

@XmlRootElement(name = "SubtractResponse", namespace = "http://tekup.tn/calculator")
@XmlAccessorType(XmlAccessType.FIELD)
class SubtractResponse extends OperationResult {}

@XmlRootElement(name = "MultiplyRequest", namespace = "http://tekup.tn/calculator")
@XmlAccessorType(XmlAccessType.FIELD)
class MultiplyRequest extends BinaryOperands {}

@XmlRootElement(name = "MultiplyResponse", namespace = "http://tekup.tn/calculator")
@XmlAccessorType(XmlAccessType.FIELD)
class MultiplyResponse extends OperationResult {}

@XmlRootElement(name = "DivideRequest", namespace = "http://tekup.tn/calculator")
@XmlAccessorType(XmlAccessType.FIELD)
class DivideRequest extends BinaryOperands {}

@XmlRootElement(name = "DivideResponse", namespace = "http://tekup.tn/calculator")
@XmlAccessorType(XmlAccessType.FIELD)
class DivideResponse extends OperationResult {}

@XmlRootElement(name = "ModuloRequest", namespace = "http://tekup.tn/calculator")
@XmlAccessorType(XmlAccessType.FIELD)
class ModuloRequest extends BinaryOperands {}

@XmlRootElement(name = "ModuloResponse", namespace = "http://tekup.tn/calculator")
@XmlAccessorType(XmlAccessType.FIELD)
class ModuloResponse extends OperationResult {}

@XmlRootElement(name = "PowerRequest", namespace = "http://tekup.tn/calculator")
@XmlAccessorType(XmlAccessType.FIELD)
class PowerRequest extends BinaryOperands {}

@XmlRootElement(name = "PowerResponse", namespace = "http://tekup.tn/calculator")
@XmlAccessorType(XmlAccessType.FIELD)
class PowerResponse extends OperationResult {}

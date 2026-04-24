package tn.tekup.soaptp.temperature.endpoint;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;
import tn.tekup.soaptp.temperature.service.TemperatureService;

@Endpoint
public class TemperatureEndpoint {

    private static final String NAMESPACE_URI = "http://tekup.tn/temperature";
    private final TemperatureService temperatureService;

    public TemperatureEndpoint(TemperatureService temperatureService) {
        this.temperatureService = temperatureService;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "CelsiusToFahrenheitRequest")
    @ResponsePayload
    public CelsiusToFahrenheitResponse celsiusToFahrenheit(@RequestPayload CelsiusToFahrenheitRequest request) {
        CelsiusToFahrenheitResponse response = new CelsiusToFahrenheitResponse();
        response.setResult(temperatureService.celsiusToFahrenheit(request.getCelsius()));
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "FahrenheitToCelsiusRequest")
    @ResponsePayload
    public FahrenheitToCelsiusResponse fahrenheitToCelsius(@RequestPayload FahrenheitToCelsiusRequest request) {
        FahrenheitToCelsiusResponse response = new FahrenheitToCelsiusResponse();
        response.setResult(temperatureService.fahrenheitToCelsius(request.getFahrenheit()));
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "CelsiusToKelvinRequest")
    @ResponsePayload
    public CelsiusToKelvinResponse celsiusToKelvin(@RequestPayload CelsiusToKelvinRequest request) {
        CelsiusToKelvinResponse response = new CelsiusToKelvinResponse();
        response.setResult(temperatureService.celsiusToKelvin(request.getCelsius()));
        return response;
    }
}


@XmlAccessorType(XmlAccessType.FIELD)
class TemperatureResult {
    @XmlElement(namespace = "http://tekup.tn/temperature")
    private double result;

    public double getResult() { return result; }
    public void setResult(double result) { this.result = result; }
}

@XmlRootElement(name = "CelsiusToFahrenheitRequest", namespace = "http://tekup.tn/temperature")
@XmlAccessorType(XmlAccessType.FIELD)
class CelsiusToFahrenheitRequest {
    @XmlElement(namespace = "http://tekup.tn/temperature")
    private double celsius;

    public double getCelsius() { return celsius; }
    public void setCelsius(double celsius) { this.celsius = celsius; }
}

@XmlRootElement(name = "CelsiusToFahrenheitResponse", namespace = "http://tekup.tn/temperature")
@XmlAccessorType(XmlAccessType.FIELD)
class CelsiusToFahrenheitResponse extends TemperatureResult {}

@XmlRootElement(name = "FahrenheitToCelsiusRequest", namespace = "http://tekup.tn/temperature")
@XmlAccessorType(XmlAccessType.FIELD)
class FahrenheitToCelsiusRequest {
    @XmlElement(namespace = "http://tekup.tn/temperature")
    private double fahrenheit;

    public double getFahrenheit() { return fahrenheit; }
    public void setFahrenheit(double fahrenheit) { this.fahrenheit = fahrenheit; }
}

@XmlRootElement(name = "FahrenheitToCelsiusResponse", namespace = "http://tekup.tn/temperature")
@XmlAccessorType(XmlAccessType.FIELD)
class FahrenheitToCelsiusResponse extends TemperatureResult {}

@XmlRootElement(name = "CelsiusToKelvinRequest", namespace = "http://tekup.tn/temperature")
@XmlAccessorType(XmlAccessType.FIELD)
class CelsiusToKelvinRequest {
    @XmlElement(namespace = "http://tekup.tn/temperature")
    private double celsius;

    public double getCelsius() { return celsius; }
    public void setCelsius(double celsius) { this.celsius = celsius; }
}

@XmlRootElement(name = "CelsiusToKelvinResponse", namespace = "http://tekup.tn/temperature")
@XmlAccessorType(XmlAccessType.FIELD)
class CelsiusToKelvinResponse extends TemperatureResult {}

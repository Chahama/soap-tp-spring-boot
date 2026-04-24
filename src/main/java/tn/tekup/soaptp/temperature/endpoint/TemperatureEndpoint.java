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
    public TemperatureResponse celsiusToFahrenheit(@RequestPayload TemperatureRequest request) {
        TemperatureResponse response = new TemperatureResponse();
        response.setResult(temperatureService.celsiusToFahrenheit(request.getValue()));
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "FahrenheitToCelsiusRequest")
    @ResponsePayload
    public TemperatureResponse fahrenheitToCelsius(@RequestPayload TemperatureRequest request) {
        TemperatureResponse response = new TemperatureResponse();
        response.setResult(temperatureService.fahrenheitToCelsius(request.getValue()));
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "CelsiusToKelvinRequest")
    @ResponsePayload
    public TemperatureResponse celsiusToKelvin(@RequestPayload TemperatureRequest request) {
        TemperatureResponse response = new TemperatureResponse();
        response.setResult(temperatureService.celsiusToKelvin(request.getValue()));
        return response;
    }
}


@XmlRootElement(namespace = "http://tekup.tn/temperature")
@XmlAccessorType(XmlAccessType.FIELD)
class TemperatureRequest {
    @XmlElement(namespace = "http://tekup.tn/temperature")
    private double value;
    public double getValue() { return value; }
    public void setValue(double value) { this.value = value; }
}

@XmlRootElement(namespace = "http://tekup.tn/temperature")
@XmlAccessorType(XmlAccessType.FIELD)
class TemperatureResponse {
    @XmlElement(namespace = "http://tekup.tn/temperature")
    private double result;
    public double getResult() { return result; }
    public void setResult(double result) { this.result = result; }
}
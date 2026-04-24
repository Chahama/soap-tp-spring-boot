package tn.tekup.soaptp.temperature.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;
import org.springframework.xml.xsd.SimpleXsdSchema;
import org.springframework.xml.xsd.XsdSchema;

@Configuration
public class TemperatureConfig {

    @Bean(name = "temperature")
    public DefaultWsdl11Definition temperatureWsdl11Definition(XsdSchema temperatureSchema) {
        DefaultWsdl11Definition wsdl11Definition = new DefaultWsdl11Definition();
        wsdl11Definition.setPortTypeName("TemperaturePort");
        wsdl11Definition.setLocationUri("/ws");
        wsdl11Definition.setTargetNamespace("http://tekup.tn/temperature");
        wsdl11Definition.setSchema(temperatureSchema);
        return wsdl11Definition;
    }

    @Bean
    public XsdSchema temperatureSchema() {
        return new SimpleXsdSchema(new ClassPathResource("wsdl/temperature.xsd"));
    }
}
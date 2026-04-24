package tn.tekup.soaptp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SoapTpApplication {
	public static void main(String[] args) {
		SpringApplication.run(SoapTpApplication.class, args);
		System.out.println("===================================");
		System.out.println("  SERVEUR SOAP DÉMARRÉ !");
		System.out.println("  Calculatrice: http://localhost:8099/ws/calculator.wsdl");
		System.out.println("  Température:  http://localhost:8099/ws/temperature.wsdl");
		System.out.println("===================================");
	}
}
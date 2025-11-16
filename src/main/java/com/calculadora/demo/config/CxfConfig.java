package com.calculadora.demo.config;

import com.calculadora.demo.service.CalculatorService;
import org.apache.cxf.Bus;
import org.apache.cxf.jaxws.EndpointImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import jakarta.xml.ws.Endpoint;

@Configuration
public class CxfConfig {

    @Bean
    public Endpoint endpoint(CalculatorService calculatorService, Bus bus) {
        EndpointImpl endpoint = new EndpointImpl(bus, calculatorService);
        endpoint.publish("/calculadora");
        return (Endpoint) endpoint;
    }
}

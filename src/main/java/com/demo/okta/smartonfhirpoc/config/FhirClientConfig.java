package com.demo.okta.smartonfhirpoc.config;

import ca.uhn.fhir.context.FhirContext;
import ca.uhn.fhir.rest.client.api.IGenericClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FhirClientConfig {

    // Base URL of your HAPI FHIR server (Standalone or Docker)
    private static final String FHIR_BASE_URL = "http://localhost:8080/fhir";

    /**
     * Create a FhirContext for R4 version
     */
    @Bean
    public FhirContext fhirContext() {
        return FhirContext.forR4();
    }

    /**
     * Create a generic FHIR client for interacting with the FHIR server
     */
    @Bean
    public IGenericClient fhirClient(FhirContext fhirContext) {
        return fhirContext.newRestfulGenericClient(FHIR_BASE_URL);
    }
}

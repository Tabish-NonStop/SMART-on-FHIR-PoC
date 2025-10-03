package com.demo.okta.smartonfhirpoc.controller;

import ca.uhn.fhir.rest.api.MethodOutcome;
import ca.uhn.fhir.rest.client.api.IGenericClient;
import org.hl7.fhir.r4.model.Patient;
import org.hl7.fhir.r4.model.IdType;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/patient")
public class PatientController {

    private final IGenericClient fhirClient;

    public PatientController(IGenericClient fhirClient) {
        this.fhirClient = fhirClient;
    }

    @GetMapping("/status")
    public String status() {
        return "OK";
    }

    @PostMapping("/create")
    public String createPatient(@RequestParam String familyName) {
        Patient patient = new Patient();
        patient.addName().setFamily(familyName).addGiven("Test");
        patient.setId(UUID.randomUUID().toString());

        MethodOutcome outcome = fhirClient.create().resource(patient).execute();
        return "Created Patient ID: " + outcome.getId().getValue();
    }

    @GetMapping("/read/{id}")
    public Patient readPatient(@PathVariable String id) {
        return fhirClient.read().resource(Patient.class).withId(id).execute();
    }

    @PutMapping("/update/{id}")
    public String updatePatient(@PathVariable String id, @RequestParam String newFamilyName) {
        Patient patient = fhirClient.read().resource(Patient.class).withId(id).execute();
        patient.getNameFirstRep().setFamily(newFamilyName);
        fhirClient.update().resource(patient).execute();
        return "Updated Patient ID: " + id;
    }

    @DeleteMapping("/delete/{id}")
    public String deletePatient(@PathVariable String id) {
        fhirClient.delete().resourceById(new IdType("Patient", id)).execute();
        return "Deleted Patient ID: " + id;
    }
}

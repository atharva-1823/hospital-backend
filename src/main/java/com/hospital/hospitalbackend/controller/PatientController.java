package com.hospital.hospitalbackend.controller;

import com.hospital.hospitalbackend.entity.Patient;
import com.hospital.hospitalbackend.service.PatientService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patients")
@CrossOrigin(origins = "http://localhost:5173")
public class PatientController {

    private final PatientService service;

    public PatientController(PatientService service) {
        this.service = service;
    }

    @PostMapping
    public Patient addPatient(@RequestBody Patient patient) {
        return service.addPatient(patient);
    }

    @GetMapping
    public List<Patient> getAllPatients() {
        return service.getAllPatients();
    }

    @DeleteMapping("/{id}")
    public String deletePatient(@PathVariable String id) {
        service.deletePatient(id);
        return "Patient Deleted Successfully";
    }
}
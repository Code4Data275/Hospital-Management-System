
package controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import model.Patient;
import service.PatientService;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private PatientService patientService;

    // Setter Injection
    public void setPatientService(PatientService patientService) {
        this.patientService = patientService;
    }

    @GetMapping
    public List<Patient> getAllPatients() {
        return patientService.getAllPatients();
    }

    @PostMapping
    public Patient addPatient(@RequestBody Patient patient) {
        return patientService.addPatient(patient);
    }
}


package service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import model.Patient;

@Component
public class PatientService {

    private List<Patient> patients = new ArrayList<>();

    private int patientCounter = 201;

    public PatientService() {

    }

    public Patient addPatient(Patient patient) {

        patient.setPatientId(patientCounter++);

        patients.add(patient);

        return patient;
    }

    public List<Patient> getAllPatients() {
        return patients;
    }

    public Patient getPatientById(int patientId) {

        for (Patient patient : patients) {

            if (patient.getPatientId() == patientId) {
                return patient;
            }
        }

        return null;
    }
}

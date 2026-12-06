package service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import model.Patient;

@Component
public class PatientService {
	private List<Patient> patients = new ArrayList<>();
	
	public PatientService() {
		patients.add(new Patient(201, "Anuj", 22, "Fever"));
		patients.add(new Patient(202, "Rohan", 25, "Headache"));
	}
	
	public void AddPatient(Patient patient) {
		patients.add(patient);
	}
	
	public List<Patient> getAllPatients(){
		return patients;
	}
	
	public Patient getPatientById(int patientId) {
		for(Patient patient : patients) {
			if(patient.getPatientId() == patientId) {
				return patient;
			}
		}
		return null;
	}
}

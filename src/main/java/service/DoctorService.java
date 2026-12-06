package service;

import java.util.*;

import org.springframework.stereotype.Component;

import model.Doctor;

@Component
public class DoctorService {
	private List<Doctor> doctors = new ArrayList<>();
	
	public DoctorService() {
		doctors.add(new Doctor(101, "Dr. Rahul", "Cardiologist", true));
		doctors.add(new Doctor(102, "Dr. Priya", "Dentist", true));
		doctors.add(new Doctor(103, "Dr. Amit", "Neurologits", true));
	}
	
	public void AddDoctor(Doctor doctor) {
		doctors.add(doctor);
	}
	
	public List<Doctor> getAllDoctors(){
		return doctors;
	}
	
	public Doctor getDoctorById(int doctorId) {
		for(Doctor doctor : doctors) {
			if(doctor.getDoctorId() == doctorId) {
				return doctor;
			}
		}
		return null;
	}
	
	public List<Doctor> getAvailableDoctors(){
		List<Doctor> availableDoctors = new ArrayList<>();
		for(Doctor doctor : doctors) {
			if(doctor.isAvailable()) {
				availableDoctors.add(doctor);
			}
		}
		return availableDoctors;
	}
}

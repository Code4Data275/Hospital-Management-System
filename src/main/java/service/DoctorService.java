
package service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import model.Doctor;

@Component
public class DoctorService {

    private List<Doctor> doctors = new ArrayList<>();

    private int doctorCounter = 101;

    public DoctorService() {

    }

    public Doctor addDoctor(Doctor doctor) {

        doctor.setDoctorId(doctorCounter++);
        doctor.setAvailable(true);

        doctors.add(doctor);

        return doctor;
    }

    public List<Doctor> getAllDoctors() {
        return doctors;
    }

    public Doctor getDoctorById(int doctorId) {

        for (Doctor doctor : doctors) {

            if (doctor.getDoctorId() == doctorId) {
                return doctor;
            }
        }

        return null;
    }

    public List<Doctor> getAvailableDoctors() {

        List<Doctor> availableDoctors = new ArrayList<>();

        for (Doctor doctor : doctors) {

            if (doctor.isAvailable()) {
                availableDoctors.add(doctor);
            }
        }

        return availableDoctors;
    }
}

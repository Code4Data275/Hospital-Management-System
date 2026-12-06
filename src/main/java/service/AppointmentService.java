package service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import model.Appointment;
import model.Doctor;
import model.Patient;

@Component
public class AppointmentService {

    private DoctorService doctorService;
    private PatientService patientService;

    private List<Appointment> appointments = new ArrayList<>();

    private int appointmentCounter = 301;

    @Autowired
    public AppointmentService(DoctorService doctorService) {

        this.doctorService = doctorService;
    }

    @Autowired
    public void setPatientService(PatientService patientService) {

        this.patientService = patientService;
    }

    public boolean isDoctorAvailable(int doctorId) {

        Doctor doctor = doctorService.getDoctorById(doctorId);

        if (doctor == null) {
            return false;
        }

        return doctor.isAvailable();
    }

    public Appointment bookAppointment(int doctorId, int patientId,String date,String time) {
    	Doctor doctor = doctorService.getDoctorById(doctorId);
    	Patient patient = patientService.getPatientById(patientId);

        if (doctor == null) {
            System.out.println("Doctor not found!");
            return null;
        }

        if (patient == null) {
            System.out.println("Patient not found!");
            return null;
        }

        if (!doctor.isAvailable()) {
            System.out.println("Doctor is not available!");
            return null;
        }

        for (Appointment a : appointments) {
            if (a.getDoctor().getDoctorId() == doctorId && a.getAppointmentDate().equals(date) && a.getAppointmentTime().equals(time)) {
                System.out.println(
                    "Doctor already has an appointment at this time!"
                );

                return null;
            }
        }

        Appointment appointment = new Appointment(appointmentCounter++, date, time, doctor, patient);

        appointments.add(appointment);

        doctor.setAvailable(false);

        System.out.println("Appointment booked successfully!");

        return appointment;
    }

    public List<Appointment> getAllAppointments() {
        return appointments;
    }
}

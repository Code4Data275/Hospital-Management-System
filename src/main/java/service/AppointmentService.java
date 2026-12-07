package service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import model.Appointment;
import model.Doctor;
import model.Patient;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;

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

       LocalDate today = LocalDate.now();
       LocalTime now = LocalTime.now();
       
       for(Appointment a: appointments) {
    	   if(a.getDoctor().getDoctorId() == doctorId) {
    		   LocalDate appointmentDate = LocalDate.parse(a.getAppointmentDate());
    		   LocalTime startTime = LocalTime.parse(a.getAppointmentTime());
    		   LocalTime endTime = startTime.plusMinutes(60); 
    		   if(appointmentDate.equals(today) && now.isAfter(startTime) && now.isBefore(endTime)) {
                   return false;
               }
    	   }
       }
       return true;
    }

    public Appointment bookAppointment(int doctorId, int patientId, String date, String time) {
    	Doctor doctor = doctorService.getDoctorById(doctorId);
        Patient patient = patientService.getPatientById(patientId);

        if (doctor == null || patient == null) {
            return null;
        }

        try {
            LocalDate appointmentDate = LocalDate.parse(date);
            LocalTime appointmentTime = LocalTime.parse(time);

            LocalTime appointmentEnd = appointmentTime.plusMinutes(60);

            if (appointmentDate.isBefore(LocalDate.now())) {
                System.out.println("Cannot book a past appointment!");
                return null;
            }

            for (Appointment a : appointments) {

                if (a.getDoctor().getDoctorId() == doctorId && a.getAppointmentDate().equals(date)) {
                    LocalTime existingStart = LocalTime.parse(a.getAppointmentTime());
                    LocalTime existingEnd = existingStart.plusMinutes(60);

                    boolean overlaps = appointmentTime.isBefore(existingEnd) && appointmentEnd.isAfter(existingStart);

                    if(overlaps){
                        System.out.println("Doctor already has an overlapping appointment!");
                        return null;
                    }
                }
            }

            Appointment appointment = new Appointment(appointmentCounter++, date, time, doctor, patient);

            appointments.add(appointment);

            System.out.println("Appointment booked successfully!");

            return appointment;

        } catch (DateTimeParseException e) {

            System.out.println("Invalid date or time format!");
            return null;
        }
    }
    
    public boolean isDoctorAvailableAt(int doctorId, String date, String time) {

        try {
            LocalDate requestedDate = LocalDate.parse(date);
            LocalTime requestedStart = LocalTime.parse(time);
            LocalTime requestedEnd = requestedStart.plusMinutes(60);

            for (Appointment a : appointments) {

                if (a.getDoctor().getDoctorId() == doctorId && a.getAppointmentDate().equals(date)) {
                    LocalTime existingStart = LocalTime.parse(a.getAppointmentTime());
                    LocalTime existingEnd = existingStart.plusMinutes(60);
                    boolean overlaps = requestedStart.isBefore(existingEnd) && requestedEnd.isAfter(existingStart);

                    if(overlaps){
                        return false;
                    }
                }
            }
            
            if (requestedDate.isBefore(LocalDate.now())) {
                return false;
            }

            if (requestedDate.equals(LocalDate.now()) && !requestedStart.isAfter(LocalTime.now())) {
                return false;
            }
            return true;

        } catch (DateTimeParseException e) {
            return false;
        }
    }

    public List<Appointment> getAllAppointments() {
        return appointments;
    }
}

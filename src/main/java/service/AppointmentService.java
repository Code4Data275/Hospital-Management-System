
package service;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;

import model.Appointment;
import model.Doctor;
import model.Patient;

public class AppointmentService {

    private DoctorService doctorService;
    private PatientService patientService;

    private List<Appointment> appointments = new ArrayList<>();

    private int appointmentCounter = 301;
    
    public void setDoctorService(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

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

        for (Appointment a : appointments) {

            if (a.getDoctor().getDoctorId() == doctorId) {

                LocalDate appointmentDate =
                        LocalDate.parse(a.getAppointmentDate());

                LocalTime startTime =
                        LocalTime.parse(a.getAppointmentTime());

                LocalTime endTime = startTime.plusMinutes(60);

                if (appointmentDate.equals(today)
                        && now.isAfter(startTime)
                        && now.isBefore(endTime)) {

                    return false;
                }
            }
        }

        return true;
    }

    // Book appointment
    public Appointment bookAppointment(
            int doctorId, int patientId,
            String date, String time) {

        Doctor doctor = doctorService.getDoctorById(doctorId);

        Patient patient = patientService.getPatientById(patientId);

        if (doctor == null || patient == null) {
            return null;
        }

        try {

            LocalDate appointmentDate = LocalDate.parse(date);
            LocalTime appointmentTime = LocalTime.parse(time);

            LocalTime appointmentEnd =
                    appointmentTime.plusMinutes(60);

            // Reject past dates
            if (appointmentDate.isBefore(LocalDate.now())) {
                return null;
            }

            // Reject past times on today's date
            if (appointmentDate.equals(LocalDate.now())
                    && !appointmentTime.isAfter(LocalTime.now())) {
                return null;
            }

            // Check overlapping appointments
            for (Appointment a : appointments) {

                if (a.getDoctor().getDoctorId() == doctorId
                        && a.getAppointmentDate().equals(date)) {

                    LocalTime existingStart =
                            LocalTime.parse(a.getAppointmentTime());

                    LocalTime existingEnd =
                            existingStart.plusMinutes(60);

                    boolean overlaps =
                            appointmentTime.isBefore(existingEnd)
                            && appointmentEnd.isAfter(existingStart);

                    if (overlaps) {
                        return null;
                    }
                }
            }

            Appointment appointment = new Appointment(
                    appointmentCounter++,
                    date,
                    time,
                    doctor,
                    patient
            );

            appointments.add(appointment);

            return appointment;

        } catch (DateTimeParseException e) {
            return null;
        }
    }

    public boolean isDoctorAvailableAt(
            int doctorId, String date, String time) {

        Doctor doctor = doctorService.getDoctorById(doctorId);

        if (doctor == null) {
            return false;
        }

        try {

            LocalDate requestedDate = LocalDate.parse(date);
            LocalTime requestedStart = LocalTime.parse(time);

            LocalTime requestedEnd =
                    requestedStart.plusMinutes(60);

            if (requestedDate.isBefore(LocalDate.now())) {
                return false;
            }

            if (requestedDate.equals(LocalDate.now())
                    && !requestedStart.isAfter(LocalTime.now())) {
                return false;
            }

            for (Appointment a : appointments) {

                if (a.getDoctor().getDoctorId() == doctorId
                        && a.getAppointmentDate().equals(date)) {

                    LocalTime existingStart =
                            LocalTime.parse(a.getAppointmentTime());

                    LocalTime existingEnd =
                            existingStart.plusMinutes(60);

                    boolean overlaps =
                            requestedStart.isBefore(existingEnd)
                            && requestedEnd.isAfter(existingStart);

                    if (overlaps) {
                        return false;
                    }
                }
            }

            return true;

        } catch (DateTimeParseException e) {
            return false;
        }
    }

    // Get all appointments
    public List<Appointment> getAllAppointments() {
        return appointments;
    }
}

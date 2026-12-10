
package controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import model.Appointment;
import service.AppointmentService;
import dto.AppointmentRequest;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private AppointmentService appointmentService;

    public void setAppointmentService(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @GetMapping
    public List<Appointment> getAllAppointments() {
        return appointmentService.getAllAppointments();
    }

    @GetMapping("/availability/{doctorId}")
    public boolean checkAvailability(@PathVariable int doctorId) {
        return appointmentService.isDoctorAvailable(doctorId);
    }

    @PostMapping("/book")
    public ResponseEntity<?> bookAppointment(
            @RequestBody AppointmentRequest request) {

        Appointment appointment = appointmentService.bookAppointment(
                request.getDoctorId(),
                request.getPatientId(),
                request.getDate(),
                request.getTime()
        );

        if (appointment == null) {
            return ResponseEntity.badRequest()
                    .body("Appointment booking failed. Check doctor and patient details or availability.");
        }

        return ResponseEntity.ok(appointment);
    }

    @GetMapping("/check-availability")
    public boolean checkAvailabilityAt(
            @RequestParam int doctorId,
            @RequestParam String date,
            @RequestParam String time) {

        return appointmentService.isDoctorAvailableAt(
                doctorId, date, time
        );
    }
}

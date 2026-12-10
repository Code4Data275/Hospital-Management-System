
package controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import model.Doctor;
import service.DoctorService;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    private DoctorService doctorService;

    // Setter Injection
    public void setDoctorService(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @GetMapping
    public List<Doctor> getAllDoctors() {
        return doctorService.getAllDoctors();
    }

    @GetMapping("/available")
    public List<Doctor> getAvailableDoctors() {
        return doctorService.getAvailableDoctors();
    }

    @PostMapping
    public Doctor addDoctor(@RequestBody Doctor doctor) {
        return doctorService.addDoctor(doctor);
    }
}

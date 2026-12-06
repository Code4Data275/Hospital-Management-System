import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import config.AppConfig;
import service.DoctorService;
import service.PatientService;
import service.AppointmentService;
import model.Doctor;
import model.Patient;
import model.Appointment;

public class Main {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		
		DoctorService doctorService = context.getBean(DoctorService.class);
		PatientService patientService = context.getBean(PatientService.class);
		AppointmentService appointmentService = context.getBean(AppointmentService.class);
		
		System.out.println("\n==== ALL DOCTORS ====");
		
		for(Doctor doctor: doctorService.getAllDoctors()) {
			System.out.println(doctor);
			System.out.println("--------------------");
		}
		
		System.out.println("\n==== AVAILABLE DOCTORS ====");
		for(Doctor doctor: doctorService.getAvailableDoctors()) {
			System.out.println(doctor);
			System.out.println("--------------------");
		}
		
		for(Patient patient: patientService.getAllPatients()) {
			System.out.println(patient);
			System.out.println("--------------------");
		}
		
		
		System.out.println("\n==== BOOKING APPOINTMENT ====");
		
		Appointment appointment = appointmentService.bookAppointment(101, 201, "10-12-2026", "10:30 AM");
		
		if(appointment != null) {
			System.out.println(appointment);
		}
		
		System.out.println("\n===== DOCTORS AFTER BOOKING =====");

        for (Doctor doctor : doctorService.getAllDoctors()) {
            System.out.println(doctor);
            System.out.println("--------------------");
        }
        
        System.out.println("\n===== SECOND BOOKING ATTEMPT =====");

        appointmentService.bookAppointment(101,202,"11-12-2026","11:30 AM");
        
        context.close();
	}
}

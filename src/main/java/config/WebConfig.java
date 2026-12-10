
package config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import controller.DoctorController;
import controller.PatientController;
import controller.AppointmentController;

import service.DoctorService;
import service.PatientService;
import service.AppointmentService;

@Configuration
@EnableWebMvc
public class WebConfig implements WebMvcConfigurer {

    @Bean
    public DoctorController doctorController(DoctorService doctorService) {

        DoctorController controller = new DoctorController();
        controller.setDoctorService(doctorService);

        return controller;
    }

    @Bean
    public PatientController patientController(PatientService patientService) {

        PatientController controller = new PatientController();
        controller.setPatientService(patientService);

        return controller;
    }

    @Bean
    public AppointmentController appointmentController(AppointmentService appointmentService) {

        AppointmentController controller = new AppointmentController();
        controller.setAppointmentService(appointmentService);

        return controller;
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {

        registry.addMapping("/api/**")
                .allowedOrigins("http://localhost:3000")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*");
    }
}

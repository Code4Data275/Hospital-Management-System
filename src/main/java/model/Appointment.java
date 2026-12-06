package model;

public class Appointment {
	private int appointmentId;
	private String appointmentDate;
	private String appointmentTime;
	private Doctor doctor;
	private Patient patient;
	
	public Appointment() {
	}
	
	public Appointment(int appointmentId, String appointmentDate, String appointmentTime, Doctor doctor, Patient patient) {
		this.appointmentId = appointmentId;
		this.appointmentDate = appointmentTime;
		this.appointmentTime = appointmentTime;
		this.doctor = doctor;
		this.patient = patient;
	}
	
	public int getAppointmentId() {
		return appointmentId;
	}
	
	public void setAppointmentId(int appointmentId) {
		this.appointmentId = appointmentId;
	}
	
	public String getAppointmentDate() {
		return appointmentDate;
	}
	
	public void setAppointmentDate(String appointmentDate) {
		this.appointmentDate = appointmentDate;
	}
	
	public String getAppointmentTime() {
		return appointmentTime;
	}
	
	public void setAppointmentTime(String appointmentTime) {
		this.appointmentTime = appointmentTime;
	}

	public Doctor getDoctor() {
		return doctor;
	}
	
	public void setDoctor(Doctor doctor) {
		this.doctor = doctor;
	}
	
	public Patient getPatient() {
		return patient;
	}
	
	public void setPatient(Patient patient) {
		this.patient = patient;
	}
	
	@Override
	public String toString() {
		return "\n========== APPOINTMENT DETAILS =========="
                + "\nAppointment ID: " + appointmentId
                + "\nDoctor: " + doctor.getName()
                + "\nSpecialization: " + doctor.getSpecialization()
                + "\nPatient: " + patient.getName()
                + "\nDisease: " + patient.getDisease()
                + "\nDate: " + appointmentDate
                + "\nTime: " + appointmentTime
                + "\n=========================================";
	}
}

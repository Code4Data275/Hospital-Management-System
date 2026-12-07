
package model;

public class Doctor {

    private int doctorId;
    private String name;
    private String specialization;
    private boolean available;
    private String contactNumber;
    private String email;

    public Doctor() {
    }

    public Doctor(int doctorId, String name,
                  String specialization, boolean available) {

        this.doctorId = doctorId;
        this.name = name;
        this.specialization = specialization;
        this.available = available;
    }

    public Doctor(int doctorId, String name, String specialization,
                  boolean available, String contactNumber, String email) {

        this.doctorId = doctorId;
        this.name = name;
        this.specialization = specialization;
        this.available = available;
        this.contactNumber = contactNumber;
        this.email = email;
    }

    public int getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(int doctorId) {
        this.doctorId = doctorId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Doctor ID: " + doctorId
                + "\nName: " + name
                + "\nSpecialization: " + specialization
                + "\nAvailable: " + available
                + "\nContact: " + contactNumber
                + "\nEmail: " + email;
    }
}

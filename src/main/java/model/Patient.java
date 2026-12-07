
package model;

public class Patient {

    private int patientId;
    private String name;
    private int age;
    private String disease;
    private String contactNumber;
    private String email;

    public Patient() {
    }

    public Patient(int patientId, String name, int age, String disease) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.disease = disease;
    }

    public Patient(int patientId, String name, int age,
                   String disease, String contactNumber, String email) {

        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.disease = disease;
        this.contactNumber = contactNumber;
        this.email = email;
    }

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getDisease() {
        return disease;
    }

    public void setDisease(String disease) {
        this.disease = disease;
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
        return "Patient ID: " + patientId
                + "\nName: " + name
                + "\nAge: " + age
                + "\nDisease: " + disease
                + "\nContact: " + contactNumber
                + "\nEmail: " + email;
    }
}

public class Appointment {
    private Doctor doctor;
    private Patient patient;
    private String date;
    private double price;

    public Appointment() {
        this.doctor = null;      // или new Doctor()
        this.patient = null;     // или new Patient()
        this.date = "Not set";
        this.price = 0.0;
    }

    public Appointment(Doctor doctor, Patient patient, String date, double price) {
        this.doctor = doctor;
        this.patient = patient;
        this.date = date;
        this.price = price;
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

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }


    public void printDetails() {
        System.out.println("Appointment Details:");
        System.out.println("Doctor: " + (doctor != null ? doctor.getName() : "No doctor assigned"));
        System.out.println("Patient: " + (patient != null ? patient.getName() : "No patient assigned"));
        System.out.println("Date: " + date);
        System.out.println("Price: " + price);
    }
}
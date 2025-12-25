//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Doctor doctor1 = new Doctor("Dr. Asel");
        Patient patient1 = new Patient("Ramazan", 25, "Cold");

        Appointment appointment = new Appointment(doctor1, patient1, "2025-12-24", 5000.0);

        appointment.printDetails();
    }
}

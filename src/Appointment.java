public class Appointment extends Patient {
    private String date;

    public Appointment(String name, int age, String date) {
        super(name, age);
        this.date = date;
    }

    @Override
    public void work() {
        System.out.println("Appointment is scheduled");
    }

    @Override
    public String toString() {
        return super.toString() + ", Date: " + date;
    }
}

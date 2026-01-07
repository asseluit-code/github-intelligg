public class Doctor extends Patient {
    private String specialization;

    public Doctor(String name, int age, String specialization) {
        super(name, age);
        this.specialization = specialization;
    }

    @Override
    public void work() {
        System.out.println("Doctor is treating patients");
    }

    @Override
    public String toString() {
        return super.toString() + ", Specialization: " + specialization;
    }
}

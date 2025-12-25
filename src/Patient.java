public class Patient {
    private String name;
    private int age;
    private String diagnosis;

    // Конструктор по умолчанию
    public Patient() {
        this.name = "Unknown";
        this.age = 0;
        this.diagnosis = "Not diagnosed";
    }

    // Конструктор с одним параметром (имя пациента)
    public Patient(String name) {
        this.name = name;
        this.age = 0;
        this.diagnosis = "Not diagnosed";
    }

    // Полный конструктор
    public Patient(String name, int age, String diagnosis) {
        this.name = name;
        this.age = age;
        this.diagnosis = diagnosis;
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

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }
}

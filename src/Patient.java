public class Patient {
    protected String name;
    protected int age;

    public Patient(String name, int age) {
        setName(name);
        setAge(age);
    }

    public void setName(String name) {
        if (name != null && !name.isEmpty()) {
            this.name = name;
        } else {
            this.name = "Unknown";
        }
    }

    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        } else {
            this.age = 0;
        }
    }

    public void work() {
        System.out.println("Patient is registered in hospital");
    }

    public String toString() {
        return "Name: " + name + ", Age: " + age;
    }
}

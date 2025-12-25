public class Doctor {
    private String name;
    private String department;
    private int experience;
    private int roomNumber;

    public Doctor() {
        this.name = "Unknown";
        this.department = "General";
        this.experience = 0;
        this.roomNumber = 0;
    }

    public Doctor(String name) {
        this.name = name;
        this.department = "General";
        this.experience = 0;
        this.roomNumber = 0;
    }

    public Doctor(String name, String department, int experience, int roomNumber) {
        this.name = name;
        this.department = department;
        this.experience = experience;
        this.roomNumber = roomNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getExperience() {
        return experience;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }
}
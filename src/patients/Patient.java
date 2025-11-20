package patients;

public class Patient {
    private int id;
    private String name;
    private int age;
    private String gender;
    private String mobile;
    private String address;
    private String disease;
    private double fees;

    public Patient(int id, String name, int age, String gender, String mobile, String address, String disease, double fees) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.mobile = mobile;
        this.address = address;
        this.disease = disease;
        this.fees = fees;
    }

    public Patient(String name, int age, String gender, String mobile, String address, String disease, double fees) {
        this(0, name, age, gender, mobile, address, disease, fees);
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getGender() { return gender; }
    public String getMobile() { return mobile; }
    public String getAddress() { return address; }
    public String getDisease() { return disease; }
    public double getFees() { return fees; }

    @Override
    public String toString() {
        return String.format("%-4d %-20s %-3d %-8s %-15s %-20s %-12s %-8.2f",
                id, name, age, gender, mobile, address, disease, fees);
    }
}

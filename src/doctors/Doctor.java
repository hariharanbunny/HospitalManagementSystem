package doctors;

public class Doctor {
    private int id;
    private String name;
    private int age;
    private String qualification;
    private int experience;
    private int availableFrom;
    private int availableTo;
    private String mobile;
    private String address;
    private double salary;

    public Doctor(int id, String name, int age, String qualification, int experience,
                  int availableFrom, int availableTo, String mobile, String address, double salary) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.qualification = qualification;
        this.experience = experience;
        this.availableFrom = availableFrom;
        this.availableTo = availableTo;
        this.mobile = mobile;
        this.address = address;
        this.salary = salary;
    }

    public Doctor(String name, int age, String qualification, int experience,
                  int availableFrom, int availableTo, String mobile, String address, double salary) {
        this(0, name, age, qualification, experience, availableFrom, availableTo, mobile, address, salary);
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getQualification() { return qualification; }
    public int getExperience() { return experience; }
    public int getAvailableFrom() { return availableFrom; }
    public int getAvailableTo() { return availableTo; }
    public String getMobile() { return mobile; }
    public String getAddress() { return address; }
    public double getSalary() { return salary; }

    @Override
    public String toString() {
        return String.format("%-4d %-20s %-3d %-15s %-3d yrs %-3d-%-3d %-12s %-8.2f",
                id, name, age, qualification, experience, availableFrom, availableTo, mobile, salary);
    }
}

package doctors;

import java.util.List;
import java.util.Scanner;

public class DoctorDetails {
    private final Scanner sc = new Scanner(System.in);
    private final DoctorDAO dao = new DoctorDAO();

    public void doctorMenu() {
        while (true) {
            System.out.println("\n==== DOCTOR DETAILS ====");
            System.out.println("1. View All Doctors");
            System.out.println("2. Search Doctors by Name");
            System.out.println("3. Search Doctors by Experience (min years)");
            System.out.println("4. Search Doctors by Age");
            System.out.println("5. Search Doctors by Available Day (1=Sun..7=Sat)");
            System.out.println("6. Back");
            System.out.print("Enter choice: ");
            int ch = getInt();
            switch (ch) {
                case 1 -> printAllDoctors();
                case 2 -> searchByName();
                case 3 -> searchByExperience();
                case 4 -> searchByAge();
                case 5 -> searchByDay();
                case 6 -> { return; }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private void printAllDoctors() {
        List<Doctor> list = dao.getAllDoctors();
        if (list.isEmpty()) System.out.println("No doctors.");
        else list.forEach(d -> System.out.println(d.toString()));
    }

    private void searchByName() {
        System.out.print("Enter name (or part): ");
        String s = sc.nextLine();
        List<Doctor> list = dao.searchByName(s);
        if (list.isEmpty()) System.out.println("No doctors found.");
        else list.forEach(d -> System.out.println(d.toString()));
    }

    private void searchByExperience() {
        System.out.print("Enter minimum experience (years): ");
        int yrs = getInt();
        List<Doctor> list = dao.searchByExperienceAtLeast(yrs);
        if (list.isEmpty()) System.out.println("No doctors found.");
        else list.forEach(d -> System.out.println(d.toString()));
    }

    private void searchByAge() {
        System.out.print("Enter age: ");
        int age = getInt();
        List<Doctor> list = dao.searchByAge(age);
        if (list.isEmpty()) System.out.println("No doctors found.");
        else list.forEach(d -> System.out.println(d.toString()));
    }

    private void searchByDay() {
        System.out.print("Enter day number (1=Sun..7=Sat): ");
        int day = getInt();
        List<Doctor> list = dao.getDoctorsAvailableOnDay(day);
        if (list.isEmpty()) System.out.println("No doctors available on that day.");
        else list.forEach(d -> System.out.println(d.toString()));
    }

    private int getInt() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Enter valid number: ");
            }
        }
    }
}

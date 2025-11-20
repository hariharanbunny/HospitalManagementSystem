package admin;

import doctors.Doctor;
import doctors.DoctorDAO;
import patients.Patient;
import patients.PatientDAO;

import java.util.List;
import java.util.Scanner;

public class AdminService {
    private final Scanner sc = new Scanner(System.in);
    private final DoctorDAO doctorDAO = new DoctorDAO();
    private final PatientDAO patientDAO = new PatientDAO();

    // Admin menu as requested (1:add doctor, 2:remove, 3:view all, 4:add patient, 5:remove patient,
    // 6:view all patients, 7:total doctors)
    public void adminMenu() {
        while (true) {
            System.out.println("\n==== ADMIN MENU ====");
            System.out.println("1. Add Doctor");
            System.out.println("2. Remove Doctor");
            System.out.println("3. View All Doctors");
            System.out.println("4. Add Patient");
            System.out.println("5. Remove Patient");
            System.out.println("6. View All Patients");
            System.out.println("7. Total Doctors Present");
            System.out.println("8. Back");
            System.out.print("Enter choice: ");
            int ch = getInt();
            switch (ch) {
                case 1 -> addDoctor();
                case 2 -> removeDoctor();
                case 3 -> printAllDoctors();
                case 4 -> addPatient();
                case 5 -> removePatient();
                case 6 -> printAllPatients();
                case 7 -> System.out.println("Total doctors: " + doctorDAO.countDoctors());
                case 8 -> { return; }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private void addDoctor() {
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Age: ");
        int age = getInt();
        System.out.print("Qualification: ");
        String qual = sc.nextLine();
        System.out.print("Experience (years): ");
        int exp = getInt();
        int from, to;
        while (true) {
            System.out.print("Available from (1=Sun..7=Sat): ");
            from = getInt();
            System.out.print("Available to (1=Sun..7=Sat): ");
            to = getInt();
            if (from >= 1 && from <= 7 && to >= 1 && to <= 7 && from < to) break;
            System.out.println("Invalid range; ensure 1..7 and from < to.");
        }
        System.out.print("Mobile: ");
        String mobile = sc.nextLine();
        System.out.print("Address: ");
        String address = sc.nextLine();
        System.out.print("Salary: ");
        double salary = getDouble();

        Doctor d = new Doctor(name, age, qual, exp, from, to, mobile, address, salary);
        doctorDAO.addDoctor(d);
    }

    private void removeDoctor() {
        System.out.print("Enter doctor ID to remove: ");
        int id = getInt();
        doctorDAO.deleteDoctor(id);
    }

    public void printAllDoctors() {
        List<Doctor> list = doctorDAO.getAllDoctors();
        if (list.isEmpty()) {
            System.out.println("No doctors found.");
            return;
        }
        System.out.printf("%-4s %-20s %-3s %-15s %-10s %-8s %-12s %-8s%n",
                "ID", "Name", "Age", "Qualification", "Exp", "Avail", "Mobile", "Salary");
        System.out.println("--------------------------------------------------------------------------------");
        for (Doctor d : list) {
            System.out.printf("%-4d %-20s %-3d %-15s %-10d %d-%d   %-12s %-8.2f%n",
                    d.getId(), d.getName(), d.getAge(), d.getQualification(),
                    d.getExperience(), d.getAvailableFrom(), d.getAvailableTo(),
                    d.getMobile(), d.getSalary());
        }
    }

    private void addPatient() {
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Age: ");
        int age = getInt();
        System.out.print("Gender: ");
        String gender = sc.nextLine();
        System.out.print("Mobile: ");
        String mobile = sc.nextLine();
        System.out.print("Address: ");
        String address = sc.nextLine();
        System.out.print("Disease: ");
        String disease = sc.nextLine();
        System.out.print("Fees: ");
        double fees = getDouble();

        Patient p = new Patient(name, age, gender, mobile, address, disease, fees);
        patientDAO.addPatient(p);
    }

    private void removePatient() {
        System.out.print("Enter patient ID to remove: ");
        int id = getInt();
        patientDAO.deletePatient(id);
    }

    public void printAllPatients() {
        List<Patient> list = patientDAO.getAllPatients();
        if (list.isEmpty()) {
            System.out.println("No patients found.");
            return;
        }
        System.out.printf("%-4s %-20s %-3s %-8s %-15s %-20s %-12s %-8s%n",
                "ID", "Name", "Age", "Gender", "Mobile", "Address", "Disease", "Fees");
        System.out.println("--------------------------------------------------------------------------------");
        for (Patient p : list) {
            System.out.printf("%-4d %-20s %-3d %-8s %-15s %-20s %-12s %-8.2f%n",
                    p.getId(), p.getName(), p.getAge(), p.getGender(),
                    p.getMobile(), p.getAddress(), p.getDisease(), p.getFees());
        }
    }

    // helper methods
    private int getInt() {
        while (true) {
            try {
                String s = sc.nextLine().trim();
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.print("Enter valid number: ");
            }
        }
    }

    private double getDouble() {
        while (true) {
            try {
                String s = sc.nextLine().trim();
                return Double.parseDouble(s);
            } catch (NumberFormatException e) {
                System.out.print("Enter valid number: ");
            }
        }
    }
}

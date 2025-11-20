package patients;

import java.util.List;
import java.util.Scanner;

public class PatientDetails {
    private final Scanner sc = new Scanner(System.in);
    private final PatientDAO dao = new PatientDAO();

    public void patientMenu() {
        while (true) {
            System.out.println("\n==== PATIENT DETAILS ====");
            System.out.println("1. View All Patients");
            System.out.println("2. View Patient by Name");
            System.out.println("3. Search by Age");
            System.out.println("4. Search by Disease");
            System.out.println("5. Search by Address");
            System.out.println("6. Back");
            System.out.print("Enter choice: ");
            int ch = getInt();
            switch (ch) {
                case 1 -> viewAll();
                case 2 -> searchByName();
                case 3 -> searchByAge();
                case 4 -> searchByDisease();
                case 5 -> searchByAddress();
                case 6 -> { return; }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private void viewAll() {
        List<Patient> list = dao.getAllPatients();
        if (list.isEmpty()) System.out.println("No patients.");
        else list.forEach(p -> System.out.println(p.toString()));
    }

    private void searchByName() {
        System.out.print("Enter name (or part): ");
        String s = sc.nextLine();
        List<Patient> list = dao.searchByName(s);
        if (list.isEmpty()) System.out.println("No patients found.");
        else list.forEach(p -> System.out.println(p.toString()));
    }

    private void searchByAge() {
        System.out.print("Enter age: ");
        int age = getInt();
        List<Patient> list = dao.searchByAge(age);
        if (list.isEmpty()) System.out.println("No patients found.");
        else list.forEach(p -> System.out.println(p.toString()));
    }

    private void searchByDisease() {
        System.out.print("Enter disease (or part): ");
        String s = sc.nextLine();
        List<Patient> list = dao.searchByDisease(s);
        if (list.isEmpty()) System.out.println("No patients found.");
        else list.forEach(p -> System.out.println(p.toString()));
    }

    private void searchByAddress() {
        System.out.print("Enter address (or part): ");
        String s = sc.nextLine();
        List<Patient> list = dao.searchByAddress(s);
        if (list.isEmpty()) System.out.println("No patients found.");
        else list.forEach(p -> System.out.println(p.toString()));
    }

    private int getInt() {
        while (true) {
            try { return Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.print("Enter valid number: "); }
        }
    }
}

package main;

import admin.AdminService;
import doctors.DoctorDetails;
import patients.PatientDetails;

import java.util.Scanner;

public class MainMenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AdminService admin = new AdminService();
        DoctorDetails doctorDetails = new DoctorDetails();
        PatientDetails patientDetails = new PatientDetails();

        while (true) {
            System.out.println("\n==== HOSPITAL MANAGEMENT SYSTEM ====");
            System.out.println("1. Admin");
            System.out.println("2. View Doctors Details");
            System.out.println("3. View Patients Details");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            String s = sc.nextLine().trim();
            int choice;
            try { choice = Integer.parseInt(s); }
            catch (NumberFormatException e) { System.out.println("Enter valid number."); continue; }

            switch (choice) {
                case 1 -> admin.adminMenu();
                case 2 -> doctorDetails.doctorMenu();
                case 3 -> patientDetails.patientMenu();
                case 4 -> { System.out.println("Goodbye"); System.exit(0); }
                default -> System.out.println("Invalid option.");
            }
        }
    }
}

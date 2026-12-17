import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n===== HOSPITAL MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Add Doctor");
            System.out.println("4. View Doctors");
            System.out.println("5. Exit");
            System.out.print("Choose: ");
            int ch = sc.nextInt(); sc.nextLine();

            if (ch == 1) Patient.addPatient(sc);
            else if (ch == 2) Patient.viewPatients();
            else if (ch == 3) Doctor.addDoctor(sc);
            else if (ch == 4) Doctor.viewDoctors();
            else if (ch == 5) {
                System.out.println("Thank You!");
                break;
            } else {
                System.out.println("Wrong Choice!");
            }
        }
        sc.close();
    }
}
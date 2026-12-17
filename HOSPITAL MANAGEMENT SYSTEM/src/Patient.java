import java.sql.*;
import java.util.Scanner;

public class Patient {
    public static void addPatient(Scanner sc) {
        try {
            System.out.print("Patient Name: ");
            String name = sc.nextLine();
            System.out.print("Age: ");
            int age = sc.nextInt(); sc.nextLine();
            System.out.print("Gender: ");
            String gender = sc.nextLine();
            System.out.print("Disease: ");
            String disease = sc.nextLine();

            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO patients(name, age, gender, disease) VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, gender);
            ps.setString(4, disease);
            ps.executeUpdate();
            System.out.println("Patient Added Successfully!");
            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void viewPatients() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM patients");
            System.out.println("--- All Patients ---");
            while (rs.next()) {
                System.out.println(rs.getInt(1) + " | " + rs.getString(2) + " | " + rs.getInt(3) + " | " + rs.getString(4) + " | " + rs.getString(5));
            }
            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
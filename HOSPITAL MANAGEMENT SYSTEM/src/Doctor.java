import java.sql.*;
import java.util.Scanner;

public class Doctor {
    public static void addDoctor(Scanner sc) {
        try {
            System.out.print("Doctor Name: ");
            String name = sc.nextLine();
            System.out.print("Specialization: ");
            String spec = sc.nextLine();

            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO doctors(name, specialization) VALUES(?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, spec);
            ps.executeUpdate();
            System.out.println("Doctor Added Successfully!");
            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void viewDoctors() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM doctors");
            System.out.println("--- All Doctors ---");
            while (rs.next()) {
                System.out.println(rs.getInt(1) + " | " + rs.getString(2) + " | " + rs.getString(3));
            }
            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
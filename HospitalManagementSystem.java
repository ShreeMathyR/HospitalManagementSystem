import java.sql.*;
import java.util.Scanner;

public class HospitalManagementSystem {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n🏥 HOSPITAL MANAGEMENT SYSTEM");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Search Patient");
            System.out.println("4. Delete Patient");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addPatient();
                    break;
                case 2:
                    viewPatients();
                    break;
                case 3:
                    searchPatient();
                    break;
                case 4:
                    deletePatient();
                    break;
                case 5:
                    System.exit(0);
            }
        }
    }

    // ➤ ADD PATIENT
    static void addPatient() {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO patients(name, age, gender, disease) VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            System.out.print("Name: ");
            ps.setString(1, sc.next());

            System.out.print("Age: ");
            ps.setInt(2, sc.nextInt());

            System.out.print("Gender: ");
            ps.setString(3, sc.next());

            System.out.print("Disease: ");
            ps.setString(4, sc.next());

            ps.executeUpdate();

            System.out.println("✔ Patient Added Successfully");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // ➤ VIEW PATIENTS
    static void viewPatients() {
        try {
            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM patients");

            while (rs.next()) {
                System.out.println(
                    rs.getInt(1) + " | " +
                    rs.getString(2) + " | " +
                    rs.getInt(3) + " | " +
                    rs.getString(4) + " | " +
                    rs.getString(5)
                );
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // ➤ SEARCH PATIENT
    static void searchPatient() {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM patients WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            System.out.print("Enter ID: ");
            ps.setInt(1, sc.nextInt());

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(rs.getInt(1) + " " + rs.getString(2));
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // ➤ DELETE PATIENT
    static void deletePatient() {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "DELETE FROM patients WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            System.out.print("Enter ID: ");
            ps.setInt(1, sc.nextInt());

            ps.executeUpdate();

            System.out.println("✔ Patient Deleted");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
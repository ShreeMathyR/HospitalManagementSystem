import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {
        Connection con = null;

        try {
            // Change port if you used 3307
            String url = "jdbc:mysql://localhost:3307/hospital_db";

            String user = "root";
            String password = "shree123"; // change this

            con = DriverManager.getConnection(url, user, password);

            System.out.println("Database Connected Successfully!");

        } catch (Exception e) {
            System.out.println("Connection Failed: " + e);
        }

        return con;
    }
}
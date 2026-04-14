import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection getConnection() {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            String url = "jdbc:mysql://localhost:3306/hostel_db";
            String user = "root";
            String password = "Qwerty@10";

            con = DriverManager.getConnection(url, user, password);
            System.out.println("Connected!");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }
}
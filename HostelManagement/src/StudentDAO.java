import java.sql.*;
//import java.util.ArrayList;

public class StudentDAO {

    public static void addStudent(String name, int room, String status) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "INSERT INTO students(name, room_no, mess_status) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);
            ps.setInt(2, room);
            ps.setString(3, status);

            ps.executeUpdate();
            System.out.println("Added!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void deleteStudent(int id) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "DELETE FROM students WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Deleted!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void updateStudent(int id, String name, int room, String status) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "UPDATE students SET name=?, room_no=?, mess_status=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, name);
            ps.setInt(2, room);
            ps.setString(3, status);
            ps.setInt(4, id);

            ps.executeUpdate();
            System.out.println("Updated!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static ResultSet getAllStudents() {
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM students";
            PreparedStatement ps = con.prepareStatement(query);

            return ps.executeQuery();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
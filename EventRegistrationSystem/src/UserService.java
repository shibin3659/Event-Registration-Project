import java.sql.*;
import java.util.ArrayList;

public class UserService {

    // Validate student login
    public static boolean validateStudentLogin(String userIdOrEmail, String password) {
        String sql = "SELECT * FROM students WHERE (userid=? OR email=?) AND password=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, userIdOrEmail);
            stmt.setString(2, userIdOrEmail);
            stmt.setString(3, password);
            ResultSet rs = stmt.executeQuery();
            return rs.next();
        } catch (Exception e) {
            System.out.println("Login error: " + e.getMessage());
        }
        return false;
    }

    // Check if student is already registered (by email)
    public static boolean isStudentRegistered(String email) {
        String sql = "SELECT * FROM students WHERE email=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();
            return rs.next();
        } catch (Exception e) {
            System.out.println("Check error: " + e.getMessage());
        }
        return false;
    }

    // Add a new student
    public static void addStudent(String userId, String name, String email, String phone, String password) {
        String sql = "INSERT INTO students (userid, name, email, phone, password) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, userId);
            stmt.setString(2, name);
            stmt.setString(3, email);
            stmt.setString(4, phone);
            stmt.setString(5, password);
            stmt.executeUpdate();
        } catch (Exception e) {
            System.out.println("Add student error: " + e.getMessage());
        }
    }

    // Get all events (for StudentDashboard)
    public ArrayList<String[]> getAllEvents(String search, String sortBy) {
        ArrayList<String[]> events = new ArrayList<>();
        String sql = "SELECT id, name, date, place FROM events WHERE name LIKE ? OR place LIKE ? ORDER BY " + sortBy;
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            String searchPattern = "%" + search + "%";
            stmt.setString(1, searchPattern);
            stmt.setString(2, searchPattern);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                String[] row = {
                        String.valueOf(rs.getInt("id")),
                        rs.getString("name"),
                        rs.getString("date"),
                        rs.getString("place")
                };
                events.add(row);
            }
        } catch (Exception e) {
            System.out.println("Get events error: " + e.getMessage());
        }
        return events;
    }

    // Register student to event
    public void registerStudentToEvent(int studentId, int eventId) {
        // Check if already registered
        String checkSql = "SELECT * FROM registrations WHERE student_id=? AND event_id=?";
        String insertSql = "INSERT INTO registrations (student_id, event_id) VALUES (?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement checkStmt = conn.prepareStatement(checkSql)) {
            checkStmt.setInt(1, studentId);
            checkStmt.setInt(2, eventId);
            ResultSet rs = checkStmt.executeQuery();
            if (rs.next()) {
                // Already registered
                return;
            }
            try (PreparedStatement insertStmt = conn.prepareStatement(insertSql)) {
                insertStmt.setInt(1, studentId);
                insertStmt.setInt(2, eventId);
                insertStmt.executeUpdate();
            }
        } catch (Exception e) {
            System.out.println("Register error: " + e.getMessage());
        }
    }
}
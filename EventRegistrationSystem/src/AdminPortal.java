import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class AdminPortal extends JFrame {

    private JButton btnStudents, btnEvents, btnRegistrations;
    private JTable table;
    private DefaultTableModel tableModel;

    public AdminPortal() {
        setTitle("Admin Portal - College Event Registration");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(15, 15));
        setLocationRelativeTo(null);

        // --- Buttons Panel ---
        JPanel topPanel = new JPanel();
        topPanel.setBackground(new Color(245, 250, 255));
        btnStudents = new JButton("View Students");
        btnEvents = new JButton("View Events");
        btnRegistrations = new JButton("View Registrations");

        btnStudents.setBackground(new Color(0, 153, 255));
        btnStudents.setForeground(Color.BLACK);
        btnEvents.setBackground(new Color(0, 204, 153));
        btnEvents.setForeground(Color.BLACK);
        btnRegistrations.setBackground(new Color(255, 204, 0));
        btnRegistrations.setForeground(Color.BLACK);

        btnStudents.setFocusPainted(false);
        btnEvents.setFocusPainted(false);
        btnRegistrations.setFocusPainted(false);

        topPanel.add(btnStudents);
        topPanel.add(btnEvents);
        topPanel.add(btnRegistrations);

        add(topPanel, BorderLayout.NORTH);

        // --- Table for displaying info ---
        tableModel = new DefaultTableModel();
        table = new JTable(tableModel);
        table.setRowHeight(28);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 15));
        table.setSelectionBackground(new Color(204, 229, 255));
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // --- Admin Actions Panel ---
        JPanel actionsPanel = new JPanel();
        actionsPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 10));
        actionsPanel.setBackground(new Color(245, 250, 255));

        JButton btnAddEvent = new JButton("Add Event");
        JButton btnEditEvent = new JButton("Edit Event");
        JButton btnAddStudent = new JButton("Add Student");
        JButton btnAddRegistration = new JButton("Add Registration");

        btnAddEvent.setBackground(new Color(0, 153, 255));
        btnAddEvent.setForeground(Color.BLACK);
        btnEditEvent.setBackground(new Color(102, 153, 255));
        btnEditEvent.setForeground(Color.BLACK);
        btnAddStudent.setBackground(new Color(0, 204, 153));
        btnAddStudent.setForeground(Color.BLACK);
        btnAddRegistration.setBackground(new Color(255, 204, 0));
        btnAddRegistration.setForeground(Color.BLACK);

        btnAddEvent.setFocusPainted(false);
        btnEditEvent.setFocusPainted(false);
        btnAddStudent.setFocusPainted(false);
        btnAddRegistration.setFocusPainted(false);

        actionsPanel.add(btnAddEvent);
        actionsPanel.add(btnEditEvent);
        actionsPanel.add(btnAddStudent);
        actionsPanel.add(btnAddRegistration);

        add(actionsPanel, BorderLayout.SOUTH);

        // --- Button Actions ---
        btnStudents.addActionListener(e -> showStudents());
        btnEvents.addActionListener(e -> showEvents());
        btnRegistrations.addActionListener(e -> showRegistrations());

        btnAddEvent.addActionListener(e -> showAddEventDialog());
        btnEditEvent.addActionListener(e -> showEditEventDialog());
        btnAddStudent.addActionListener(e -> showAddStudentDialog());
        btnAddRegistration.addActionListener(e -> showAddRegistrationDialog());

        setVisible(true);
    }

    // --------------------------
    // Fetch and display students
    // --------------------------
    private void showStudents() {
        tableModel.setRowCount(0); // clear table
        tableModel.setColumnCount(0);
        tableModel.addColumn("ID");
        tableModel.addColumn("UserID");
        tableModel.addColumn("Name");
        tableModel.addColumn("Email");
        tableModel.addColumn("Phone");

        String sql = "SELECT id, userid, name, email, phone FROM students";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Object[] row = {
                        rs.getInt("id"),
                        rs.getString("userid"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("phone")
                };
                tableModel.addRow(row);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error fetching students: " + e.getMessage());
        }
    }

    // --------------------------
    // Fetch and display events
    // --------------------------
    private void showEvents() {
        tableModel.setRowCount(0);
        tableModel.setColumnCount(0);
        tableModel.addColumn("ID");
        tableModel.addColumn("Name");
        tableModel.addColumn("Date");
        tableModel.addColumn("Place");
        tableModel.addColumn("Description");
        tableModel.addColumn("Chief Guests");
        tableModel.addColumn("KTU Points");

        String sql = "SELECT * FROM events";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Object[] row = {
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("date"),
                        rs.getString("place"),
                        rs.getString("description"),
                        rs.getString("chief_guests"),
                        rs.getInt("ktu_points")
                };
                tableModel.addRow(row);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error fetching events: " + e.getMessage());
        }
    }

    // --------------------------
    // Fetch and display registrations
    // --------------------------
    private void showRegistrations() {
        tableModel.setRowCount(0);
        tableModel.setColumnCount(0);
        tableModel.addColumn("Student Name");
        tableModel.addColumn("Event Name");

        String sql = "SELECT s.name AS student_name, e.name AS event_name " +
                     "FROM registrations r " +
                     "JOIN students s ON r.student_id = s.id " +
                     "JOIN events e ON r.event_id = e.id";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Object[] row = {
                        rs.getString("student_name"),
                        rs.getString("event_name")
                };
                tableModel.addRow(row);
            }

         } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error fetching registrations: " + e.getMessage());
        }
    }

    // --------------------------
    // Dialogs for adding entries
    // --------------------------
    private void showAddEventDialog() {
        JTextField nameField = new JTextField();
        JTextField dateField = new JTextField();
        JTextField placeField = new JTextField();
        JTextField descField = new JTextField();
        JTextField guestsField = new JTextField();
        JTextField pointsField = new JTextField();

        Object[] fields = {
            "Name:", nameField,
            "Date (YYYY-MM-DD):", dateField,
            "Place:", placeField,
            "Description:", descField,
            "Chief Guests:", guestsField,
            "KTU Points:", pointsField
        };

        int option = JOptionPane.showConfirmDialog(this, fields, "Add Event", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(
                    "INSERT INTO events (name, date, place, description, chief_guests, ktu_points) VALUES (?, ?, ?, ?, ?, ?)")) {
                stmt.setString(1, nameField.getText());
                stmt.setString(2, dateField.getText());
                stmt.setString(3, placeField.getText());
                stmt.setString(4, descField.getText());
                stmt.setString(5, guestsField.getText());
                stmt.setInt(6, Integer.parseInt(pointsField.getText()));
                stmt.executeUpdate();
                JOptionPane.showMessageDialog(this, "Event added successfully!");
                showEvents();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error adding event: " + ex.getMessage());
            }
        }
    }

    // --------------------------
    // Dialog for editing event
    // --------------------------
    private void showEditEventDialog() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1 || tableModel.getColumnCount() < 7) {
            JOptionPane.showMessageDialog(this, "Please select an event row to edit (from Events view).");
            return;
        }
        int eventId = Integer.parseInt(tableModel.getValueAt(selectedRow, 0).toString());
        JTextField nameField = new JTextField(tableModel.getValueAt(selectedRow, 1).toString());
        JTextField dateField = new JTextField(tableModel.getValueAt(selectedRow, 2).toString());
        JTextField placeField = new JTextField(tableModel.getValueAt(selectedRow, 3).toString());
        JTextField descField = new JTextField(tableModel.getValueAt(selectedRow, 4).toString());
        JTextField guestsField = new JTextField(tableModel.getValueAt(selectedRow, 5).toString());
        JTextField pointsField = new JTextField(tableModel.getValueAt(selectedRow, 6).toString());

        Object[] fields = {
            "Name:", nameField,
            "Date (YYYY-MM-DD):", dateField,
            "Place:", placeField,
            "Description:", descField,
            "Chief Guests:", guestsField,
            "KTU Points:", pointsField
        };

        int option = JOptionPane.showConfirmDialog(this, fields, "Edit Event", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(
                    "UPDATE events SET name=?, date=?, place=?, description=?, chief_guests=?, ktu_points=? WHERE id=?")) {
                stmt.setString(1, nameField.getText());
                stmt.setString(2, dateField.getText());
                stmt.setString(3, placeField.getText());
                stmt.setString(4, descField.getText());
                stmt.setString(5, guestsField.getText());
                stmt.setInt(6, Integer.parseInt(pointsField.getText()));
                stmt.setInt(7, eventId);
                stmt.executeUpdate();
                JOptionPane.showMessageDialog(this, "Event updated successfully!");
                showEvents();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error updating event: " + ex.getMessage());
            }
        }
    }

    private void showAddStudentDialog() {
        JTextField useridField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField emailField = new JTextField();
        JTextField phoneField = new JTextField();
        JTextField passwordField = new JTextField();

        Object[] fields = {
            "User ID:", useridField,
            "Name:", nameField,
            "Email:", emailField,
            "Phone:", phoneField,
            "Password:", passwordField
        };

        int option = JOptionPane.showConfirmDialog(this, fields, "Add Student", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(
                    "INSERT INTO students (userid, name, email, phone, password) VALUES (?, ?, ?, ?, ?)")) {
                stmt.setString(1, useridField.getText());
                stmt.setString(2, nameField.getText());
                stmt.setString(3, emailField.getText());
                stmt.setString(4, phoneField.getText());
                stmt.setString(5, passwordField.getText());
                stmt.executeUpdate();
                JOptionPane.showMessageDialog(this, "Student added successfully!");
                showStudents();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error adding student: " + ex.getMessage());
            }
        }
    }

    private void showAddRegistrationDialog() {
        JTextField studentIdField = new JTextField();
        JTextField eventIdField = new JTextField();

        Object[] fields = {
            "Student ID:", studentIdField,
            "Event ID:", eventIdField
        };

        int option = JOptionPane.showConfirmDialog(this, fields, "Add Registration", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(
                    "INSERT INTO registrations (student_id, event_id) VALUES (?, ?)")) {
                stmt.setInt(1, Integer.parseInt(studentIdField.getText()));
                stmt.setInt(2, Integer.parseInt(eventIdField.getText()));
                stmt.executeUpdate();
                JOptionPane.showMessageDialog(this, "Registration added successfully!");
                showRegistrations();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error adding registration: " + ex.getMessage());
            }
        }
    }

    // --------------------------
    // Main method for testing
    // --------------------------
    public static void main(String[] args) {
        String adminId = JOptionPane.showInputDialog("Enter Admin ID:");
        String adminPassword = JOptionPane.showInputDialog("Enter Admin Password:");

        if("admin".equals(adminId) && "1234".equals(adminPassword)) {
            new AdminPortal();
        } else {
            JOptionPane.showMessageDialog(null, "Invalid admin credentials!");
        }
    }
}
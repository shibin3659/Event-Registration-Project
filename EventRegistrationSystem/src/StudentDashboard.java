import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.util.ArrayList;

public class StudentDashboard {

    public static void showDashboard(String userIdentifier) {
        JFrame frame = new JFrame("Student Dashboard - " + userIdentifier);
        frame.setSize(1200, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout(15, 15));

        UserService userService = new UserService();

        // ---------- Left Panel: Student Info ----------
        JPanel infoPanel = new JPanel();
        infoPanel.setPreferredSize(new Dimension(300, 0));
        infoPanel.setBackground(new Color(240, 248, 255));
        infoPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(0, 102, 204), 2, true),
                "Your Details",
                TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 16),
                new Color(0, 102, 204)
        ));
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));

        JLabel lblUser = new JLabel("User: " + userIdentifier);
        lblUser.setFont(new Font("Arial", Font.BOLD, 16));
        lblUser.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblUser.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        infoPanel.add(lblUser);

        JButton btnUpdate = new JButton("Update Details");
        JButton btnLogout = new JButton("Logout");
        JButton btnAbout = new JButton("About Us");

        btnUpdate.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnLogout.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnAbout.setAlignmentX(Component.CENTER_ALIGNMENT);

        btnUpdate.setMaximumSize(new Dimension(200, 35));
        btnLogout.setMaximumSize(new Dimension(200, 35));
        btnAbout.setMaximumSize(new Dimension(200, 35));

        btnUpdate.setBackground(new Color(0, 153, 255));
        btnUpdate.setForeground(Color.BLACK);
        btnLogout.setBackground(new Color(255, 77, 77));
        btnLogout.setForeground(Color.BLACK);
        btnAbout.setBackground(new Color(0, 204, 153));
        btnAbout.setForeground(Color.BLACK);

        btnUpdate.setFocusPainted(false);
        btnLogout.setFocusPainted(false);
        btnAbout.setFocusPainted(false);

        infoPanel.add(btnUpdate);
        infoPanel.add(Box.createVerticalStrut(15));
        infoPanel.add(btnLogout);
        infoPanel.add(Box.createVerticalStrut(15));
        infoPanel.add(btnAbout);

        frame.add(infoPanel, BorderLayout.WEST);

        // ---------- Center Panel: Event List ----------
        JPanel eventPanel = new JPanel(new BorderLayout(10, 10));
        eventPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(0, 102, 204), 2, true),
                "Available Events",
                TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 16),
                new Color(0, 102, 204)
        ));
        eventPanel.setBackground(Color.WHITE);

        // Top: search and sort
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        topPanel.setBackground(Color.WHITE);

        JLabel searchLabel = new JLabel("Search:");
        searchLabel.setFont(new Font("Arial", Font.BOLD, 14));
        searchLabel.setForeground(Color.BLACK);
        topPanel.add(searchLabel);

        JTextField txtSearch = new JTextField(18);
        txtSearch.setForeground(Color.BLACK); // Make search text black
        topPanel.add(txtSearch);

        JButton btnSearch = new JButton("Search");
        btnSearch.setBackground(new Color(0, 153, 255));
        btnSearch.setForeground(Color.BLACK); // Make Search button text black
        btnSearch.setFocusPainted(false);
        topPanel.add(btnSearch);

        topPanel.add(Box.createHorizontalStrut(20));

        JLabel sortLabel = new JLabel("Sort by:");
        sortLabel.setFont(new Font("Arial", Font.BOLD, 14));
        sortLabel.setForeground(Color.BLACK);
        topPanel.add(sortLabel);

        String[] sortOptions = {"date", "name", "place"};
        JComboBox<String> cmbSort = new JComboBox<>(sortOptions);
        topPanel.add(cmbSort);

        eventPanel.add(topPanel, BorderLayout.NORTH);

        // Table to display basic event info
        String[] columns = {"ID", "Name", "Date", "Place"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(model);
        table.setRowHeight(28);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 15));
        table.setSelectionBackground(new Color(204, 229, 255));
        JScrollPane scrollPane = new JScrollPane(table);
        eventPanel.add(scrollPane, BorderLayout.CENTER);

        frame.add(eventPanel, BorderLayout.CENTER);

        // Load events
        Runnable loadEvents = () -> {
            model.setRowCount(0);
            ArrayList<String[]> events = userService.getAllEvents(txtSearch.getText(), cmbSort.getSelectedItem().toString());
            for (String[] ev : events) {
                model.addRow(new Object[]{ev[0], ev[1], ev[2], ev[3]});
            }
        };
        loadEvents.run();

        // Search/Sort
        btnSearch.addActionListener(e -> loadEvents.run());
        cmbSort.addActionListener(e -> loadEvents.run());

        // Table row click: show event details popup
        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int row = table.rowAtPoint(evt.getPoint());
                if (row >= 0) {
                    int eventId = Integer.parseInt(table.getValueAt(row, 0).toString());
                    showEventDetailsPopup(eventId, userIdentifier);
                }
            }
        });

        // Update Details Button
        btnUpdate.addActionListener(e -> openUpdateDetailsPortal(userIdentifier));

        // About Us
        btnAbout.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame,
                    "<html><b>Developed by:</b><br>" +
                            "Mohammed Shibin K P, Student at SCMS School of Engineering and Technology, Kochi, Kerala (2024-2028)<br>" +
                            "Mohammed Rayhan, Student at SCMS School of Engineering and Technology, Kochi, Kerala (2024-2028)</html>",
                    "About Us", JOptionPane.INFORMATION_MESSAGE);
        });

        // Logout
        btnLogout.addActionListener(e -> {
            frame.dispose();
            LoginPortal.showLoginPortal();
        });

        frame.setVisible(true);
    }

    // ---------- Event Detail Popup ----------
    private static void showEventDetailsPopup(int eventId, String userIdentifier) {
        UserService userService = new UserService();
        JDialog popup = new JDialog((Frame) null, "Event Details", true);
        popup.setSize(480, 420);
        popup.setLayout(null);
        popup.setLocationRelativeTo(null);
        popup.getContentPane().setBackground(Color.WHITE);

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM events WHERE id=?")) {
            pstmt.setInt(1, eventId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                JLabel lblName = new JLabel("Name: " + rs.getString("name"));
                lblName.setBounds(30, 30, 400, 25);
                lblName.setFont(new Font("Arial", Font.BOLD, 16));
                popup.add(lblName);

                JLabel lblDate = new JLabel("Date: " + rs.getString("date"));
                lblDate.setBounds(30, 65, 400, 25);
                popup.add(lblDate);

                JLabel lblPlace = new JLabel("Place: " + rs.getString("place"));
                lblPlace.setBounds(30, 100, 400, 25);
                popup.add(lblPlace);

                JLabel lblGuest = new JLabel("Chief Guests: " + rs.getString("chief_guests"));
                lblGuest.setBounds(30, 135, 400, 25);
                popup.add(lblGuest);

                JLabel lblPoints = new JLabel("KTU Points: " + rs.getString("ktu_points"));
                lblPoints.setBounds(30, 170, 400, 25);
                popup.add(lblPoints);

                JTextArea txtDescription = new JTextArea("Description: " + rs.getString("description"));
                txtDescription.setBounds(30, 210, 400, 80);
                txtDescription.setLineWrap(true);
                txtDescription.setWrapStyleWord(true);
                txtDescription.setEditable(false);
                txtDescription.setBackground(new Color(245, 250, 255));
                popup.add(txtDescription);

                JButton btnRegister = new JButton("Register for Event");
                btnRegister.setBounds(140, 320, 200, 35);
                btnRegister.setBackground(new Color(0, 153, 255));
                btnRegister.setForeground(Color.BLACK);
                btnRegister.setFocusPainted(false);
                popup.add(btnRegister);

                btnRegister.addActionListener(e -> {
                    int studentId = getStudentId(userIdentifier);
                    if (studentId != -1) {
                        userService.registerStudentToEvent(studentId, eventId);
                        JOptionPane.showMessageDialog(popup, "Registered successfully!");
                        popup.dispose();
                    } else {
                        JOptionPane.showMessageDialog(popup, "Error: Student not found.");
                    }
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(popup, "Error loading event: " + e.getMessage());
        }

        popup.setVisible(true);
    }

    // ---------- Update Details Portal ----------
    private static void openUpdateDetailsPortal(String userid) {
        JFrame frame = new JFrame("Update Details - " + userid);
        frame.setSize(420, 320);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.getContentPane().setBackground(Color.WHITE);

        JLabel lblName = new JLabel("Name:");
        lblName.setBounds(30, 30, 80, 25);
        frame.add(lblName);
        JTextField txtName = new JTextField();
        txtName.setBounds(120, 30, 240, 25);
        frame.add(txtName);

        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setBounds(30, 70, 80, 25);
        frame.add(lblEmail);
        JTextField txtEmail = new JTextField();
        txtEmail.setBounds(120, 70, 240, 25);
        frame.add(txtEmail);

        JLabel lblPhone = new JLabel("Phone:");
        lblPhone.setBounds(30, 110, 80, 25);
        frame.add(lblPhone);
        JTextField txtPhone = new JTextField();
        txtPhone.setBounds(120, 110, 240, 25);
        frame.add(txtPhone);

        JButton btnUpdate = new JButton("Update");
        btnUpdate.setBounds(120, 170, 120, 35);
        btnUpdate.setBackground(new Color(0, 153, 255));
        btnUpdate.setForeground(Color.BLACK);
        btnUpdate.setFocusPainted(false);
        frame.add(btnUpdate);

        // Pre-fill current details
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM students WHERE userid=? OR email=?")) {
            pstmt.setString(1, userid);
            pstmt.setString(2, userid);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                txtName.setText(rs.getString("name"));
                txtEmail.setText(rs.getString("email"));
                txtPhone.setText(rs.getString("phone"));
            }
        } catch (Exception e) {
            System.out.println("Error loading details: " + e.getMessage());
        }

        btnUpdate.addActionListener(e -> {
            String name = txtName.getText();
            String email = txtEmail.getText();
            String phone = txtPhone.getText();
            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement pstmt = conn.prepareStatement(
                         "UPDATE students SET name=?, email=?, phone=? WHERE userid=? OR email=?")) {
                pstmt.setString(1, name);
                pstmt.setString(2, email);
                pstmt.setString(3, phone);
                pstmt.setString(4, userid);
                pstmt.setString(5, userid);
                pstmt.executeUpdate();
                JOptionPane.showMessageDialog(frame, "Details updated successfully!");
                frame.dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Error updating details: " + ex.getMessage());
            }
        });

        frame.setVisible(true);
    }

    // ---------- Helper Method: Get Student ID ----------
    private static int getStudentId(String useridOrEmail) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(
                     "SELECT id FROM students WHERE userid=? OR email=?")) {
            pstmt.setString(1, useridOrEmail);
            pstmt.setString(2, useridOrEmail);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("id");
            }
        } catch (Exception e) {
            System.out.println("Error fetching student ID: " + e.getMessage());
        }
        return -1;
    }
}
import javax.swing.*;
import java.awt.*;

public class LoginPortal {

    public static void showLoginPortal() {
        JFrame frame = new JFrame("Student Login");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 320);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(245, 250, 255));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel titleLabel = new JLabel("Student Login");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));
        titleLabel.setForeground(new Color(0, 102, 204));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2; gbc.anchor = GridBagConstraints.CENTER;
        panel.add(titleLabel, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 1; gbc.anchor = GridBagConstraints.EAST;
        JLabel userLabel = new JLabel("User ID or Email:");
        userLabel.setFont(new Font("Arial", Font.PLAIN, 15));
        panel.add(userLabel, gbc);

        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST;
        JTextField userField = new JTextField(16);
        userField.setForeground(Color.BLACK);
        panel.add(userField, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.anchor = GridBagConstraints.EAST;
        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Arial", Font.PLAIN, 15));
        panel.add(passLabel, gbc);

        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST;
        JPasswordField passField = new JPasswordField(16);
        passField.setForeground(Color.BLACK);
        panel.add(passField, gbc);

        gbc.gridx = 1; gbc.gridy = 3; gbc.anchor = GridBagConstraints.WEST;
        JCheckBox showPassword = new JCheckBox("Show Password");
        showPassword.setBackground(new Color(245, 250, 255));
        showPassword.setFont(new Font("Arial", Font.PLAIN, 13));
        showPassword.setForeground(Color.BLACK);
        panel.add(showPassword, gbc);

        showPassword.addActionListener(e -> {
            passField.setEchoChar(showPassword.isSelected() ? (char)0 : '•');
        });

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2; gbc.anchor = GridBagConstraints.CENTER;
        JButton loginBtn = new JButton("Login");
        loginBtn.setBackground(new Color(0, 153, 255));
        loginBtn.setForeground(Color.BLACK);
        loginBtn.setFont(new Font("Arial", Font.BOLD, 15));
        loginBtn.setFocusPainted(false);
        panel.add(loginBtn, gbc);

        gbc.gridy = 5;
        JButton registerBtn = new JButton("Register");
        registerBtn.setBackground(new Color(0, 204, 153));
        registerBtn.setForeground(Color.BLACK);
        registerBtn.setFont(new Font("Arial", Font.BOLD, 15));
        registerBtn.setFocusPainted(false);
        panel.add(registerBtn, gbc);

        frame.add(panel);
        frame.setVisible(true);

        // Login action
        loginBtn.addActionListener(e -> {
            String userIdOrEmail = userField.getText().trim();
            String password = new String(passField.getPassword());

            if (userIdOrEmail.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please enter both User ID/Email and Password.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Check credentials (replace with your DB logic)
            if (UserService.validateStudentLogin(userIdOrEmail, password)) {
                frame.dispose();
                StudentDashboard.showDashboard(userIdOrEmail);
            } else {
                JOptionPane.showMessageDialog(frame, "Invalid credentials. Please try again.", "Login Failed", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Register action
        registerBtn.addActionListener(e -> {
            frame.dispose();
            showRegistrationPortal();
        });
    }

    // Registration dialog
    public static void showRegistrationPortal() {
        JFrame frame = new JFrame("Student Registration");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(420, 400);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(245, 250, 255));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel titleLabel = new JLabel("Student Registration");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(new Color(0, 102, 204));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2; gbc.anchor = GridBagConstraints.CENTER;
        panel.add(titleLabel, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 1; gbc.anchor = GridBagConstraints.EAST;
        panel.add(new JLabel("User ID:"), gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST;
        JTextField userIdField = new JTextField(16);
        userIdField.setForeground(Color.BLACK);
        panel.add(userIdField, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.anchor = GridBagConstraints.EAST;
        panel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST;
        JTextField nameField = new JTextField(16);
        nameField.setForeground(Color.BLACK);
        panel.add(nameField, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.anchor = GridBagConstraints.EAST;
        panel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST;
        JTextField emailField = new JTextField(16);
        emailField.setForeground(Color.BLACK);
        panel.add(emailField, gbc);

        gbc.gridx = 0; gbc.gridy = 4; gbc.anchor = GridBagConstraints.EAST;
        panel.add(new JLabel("Phone:"), gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST;
        JTextField phoneField = new JTextField(16);
        phoneField.setForeground(Color.BLACK);
        panel.add(phoneField, gbc);

        gbc.gridx = 0; gbc.gridy = 5; gbc.anchor = GridBagConstraints.EAST;
        panel.add(new JLabel("Password:"), gbc);
        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST;
        JPasswordField passField = new JPasswordField(16);
        passField.setForeground(Color.BLACK);
        panel.add(passField, gbc);

        gbc.gridx = 1; gbc.gridy = 6; gbc.anchor = GridBagConstraints.WEST;
        JCheckBox showPassword = new JCheckBox("Show Password");
        showPassword.setBackground(new Color(245, 250, 255));
        showPassword.setFont(new Font("Arial", Font.PLAIN, 13));
        showPassword.setForeground(Color.BLACK);
        panel.add(showPassword, gbc);

        showPassword.addActionListener(e -> {
            passField.setEchoChar(showPassword.isSelected() ? (char)0 : '•');
        });

        gbc.gridx = 0; gbc.gridy = 7; gbc.gridwidth = 2; gbc.anchor = GridBagConstraints.CENTER;
        JButton registerBtn = new JButton("Register");
        registerBtn.setBackground(new Color(0, 153, 255));
        registerBtn.setForeground(Color.BLACK);
        registerBtn.setFont(new Font("Arial", Font.BOLD, 15));
        registerBtn.setFocusPainted(false);
        panel.add(registerBtn, gbc);

        frame.add(panel);
        frame.setVisible(true);

        registerBtn.addActionListener(e -> {
            String userId = userIdField.getText().trim();
            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            String phone = phoneField.getText().trim();
            String password = new String(passField.getPassword());

            if (userId.isEmpty() || name.isEmpty() || email.isEmpty() || phone.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Please fill all fields.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Registration logic (replace with your DB logic)
            if (UserService.isStudentRegistered(email)) {
                JOptionPane.showMessageDialog(frame, "Student already registered with this email.", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                UserService.addStudent(userId, name, email, phone, password);
                JOptionPane.showMessageDialog(frame, "Registration successful! Please login.");
                frame.dispose();
                showLoginPortal();
            }
        });
    }
}

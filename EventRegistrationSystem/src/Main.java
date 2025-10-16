import javax.swing.*;
import java.awt.*;

public class Main {

    public static void main(String[] args) {
        // Set a modern look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        // Initial choice dialog
        String[] options = {"Student", "Admin"};
        int choice = JOptionPane.showOptionDialog(
                null,
                "Login as Student or Admin?",
                "College Event Registration",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]
        );

        if (choice == 0) { // Student
            LoginPortal.showLoginPortal(); // your existing student login/register portal
        } else if (choice == 1) { // Admin
            showAdminLogin();
        } else {
            System.exit(0); // closed dialog
        }
    }

    // Admin login dialog
    private static void showAdminLogin() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(245, 250, 255));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);

        JLabel titleLabel = new JLabel("Admin Login");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(new Color(0, 102, 204));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2; gbc.anchor = GridBagConstraints.CENTER;
        panel.add(titleLabel, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 1; gbc.anchor = GridBagConstraints.EAST;
        JLabel idLabel = new JLabel("Admin ID:");
        idLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        idLabel.setForeground(new Color(60, 60, 60));
        panel.add(idLabel, gbc);

        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST;
        JTextField adminIdField = new JTextField(15);
        adminIdField.setToolTipText("Enter your admin username");
        panel.add(adminIdField, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.anchor = GridBagConstraints.EAST;
        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        passLabel.setForeground(new Color(60, 60, 60));
        panel.add(passLabel, gbc);

        gbc.gridx = 1; gbc.anchor = GridBagConstraints.WEST;
        JPasswordField adminPasswordField = new JPasswordField(15);
        adminPasswordField.setToolTipText("Enter your password");
        panel.add(adminPasswordField, gbc);

        gbc.gridx = 1; gbc.gridy = 3; gbc.anchor = GridBagConstraints.WEST;
        JCheckBox showPassword = new JCheckBox("Show Password");
        showPassword.setBackground(new Color(245, 250, 255));
        panel.add(showPassword, gbc);

        showPassword.addActionListener(e -> {
            adminPasswordField.setEchoChar(showPassword.isSelected() ? (char)0 : '•');
        });

        // Add a login icon (optional, uses built-in info icon)
        Icon icon = UIManager.getIcon("OptionPane.informationIcon");

        int option = JOptionPane.showConfirmDialog(
                null, panel, "Admin Login", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE, icon);

        if (option == JOptionPane.OK_OPTION) {
            String adminId = adminIdField.getText();
            String adminPassword = new String(adminPasswordField.getPassword());

            if ("admin".equals(adminId) && "1234".equals(adminPassword)) {
                JOptionPane.showMessageDialog(null, "Welcome, Admin!", "Success", JOptionPane.INFORMATION_MESSAGE);
                new AdminPortal(); // launch admin portal
            } else {
                JOptionPane.showMessageDialog(null, "Invalid admin credentials!", "Error", JOptionPane.ERROR_MESSAGE);
                showAdminLogin(); // retry
            }
        }
    }
}
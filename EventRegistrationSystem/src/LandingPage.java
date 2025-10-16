import javax.swing.*;

public class LandingPage {
    public static void showLanding() {
        JFrame frame = new JFrame("College Event Registration");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);

        JLabel lblWelcome = new JLabel("Welcome to College Event Registration", SwingConstants.CENTER);
        lblWelcome.setBounds(20, 30, 360, 30);
        frame.add(lblWelcome);

        JButton btnStudent = new JButton("Student Portal");
        btnStudent.setBounds(100, 100, 200, 40);
        frame.add(btnStudent);

        JButton btnAdmin = new JButton("Admin Portal");
        btnAdmin.setBounds(100, 160, 200, 40);
        frame.add(btnAdmin);

        // Button actions
        btnStudent.addActionListener(e -> {
            frame.dispose();
            LoginPortal.showLoginPortal(); // Opens student login/signup
        });

        btnAdmin.addActionListener(e -> {
            frame.dispose();
            AdminPortal.showAdminLogin(); // Opens admin login
        });

        frame.setVisible(true);
    }

    public static void main(String[] args) {
        showLanding();
    }
}

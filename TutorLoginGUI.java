import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class TutorLoginGUI extends JFrame {

    public TutorLoginGUI() {
        setTitle("TutorHub - Tutor Login");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 2, 10, 10));
        panel.setBackground(new Color(18, 18, 18));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        // Title
        JLabel title = new JLabel("Tutor Login");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setForeground(new Color(149, 117, 205));

        // Labels
        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setForeground(Color.WHITE);
        lblEmail.setFont(new Font("Arial", Font.PLAIN, 13));

        JLabel lblPass = new JLabel("Password:");
        lblPass.setForeground(Color.WHITE);
        lblPass.setFont(new Font("Arial", Font.PLAIN, 13));

        // Fields
        JTextField txtEmail = new JTextField();
        txtEmail.setBackground(new Color(40, 40, 40));
        txtEmail.setForeground(Color.WHITE);
        txtEmail.setCaretColor(Color.WHITE);

        JPasswordField txtPass = new JPasswordField();
        txtPass.setBackground(new Color(40, 40, 40));
        txtPass.setForeground(Color.WHITE);
        txtPass.setCaretColor(Color.WHITE);

        // Buttons
        JButton btnLogin = new JButton("Login");
        btnLogin.setBackground(new Color(149, 117, 205));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);
        btnLogin.setBorderPainted(false);
        btnLogin.setFont(new Font("Arial", Font.BOLD, 14));
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JButton btnBack = new JButton("Back");
        btnBack.setBackground(new Color(200, 50, 50));
        btnBack.setForeground(Color.WHITE);
        btnBack.setFocusPainted(false);
        btnBack.setBorderPainted(false);
        btnBack.setFont(new Font("Arial", Font.BOLD, 14));
        btnBack.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Login action
        btnLogin.addActionListener(e -> {
            String email = txtEmail.getText().trim();
            String pass  = new String(txtPass.getPassword()).trim();

            if (email.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(null, "❌ Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                Connection con = DBConnection.getConnection();
                String query = "SELECT * FROM Tutor WHERE email = ? AND password = ?";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setString(1, email);
                ps.setString(2, pass);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    int tutorId   = rs.getInt("tutor_id");
                    String tutorName = rs.getString("name");
                    JOptionPane.showMessageDialog(null, "✅ Welcome " + tutorName + "!", "Login Successful", JOptionPane.INFORMATION_MESSAGE);
                    dispose();
                    new TutorDashboardGUI(tutorId, tutorName);
                } else {
                    JOptionPane.showMessageDialog(null, "❌ Invalid email or password!", "Login Failed", JOptionPane.ERROR_MESSAGE);
                }
                con.close();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "❌ Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnBack.addActionListener(e -> dispose());

        // Add to panel
        panel.add(title);       panel.add(new JLabel());
        panel.add(lblEmail);    panel.add(txtEmail);
        panel.add(lblPass);     panel.add(txtPass);
        panel.add(btnLogin);    panel.add(btnBack);

        add(panel);
        setVisible(true);
    }
}
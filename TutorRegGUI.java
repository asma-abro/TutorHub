import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class TutorRegGUI extends JFrame {

    public TutorRegGUI() {
        setTitle("TutorHub - Tutor Registration");
        setSize(450, 480);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(8, 2, 10, 10));
        panel.setBackground(new Color(18, 18, 18));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel title = new JLabel("Tutor Registration");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setForeground(new Color(149, 117, 205));

        JLabel lblName    = createLabel("Full Name:");
        JLabel lblEmail   = createLabel("Email:");
        JLabel lblPass    = createLabel("Password:");
        JLabel lblSubject = createLabel("Subject You Teach:");
        JLabel lblRate    = createLabel("Hourly Rate (PKR/hr):");

        JTextField txtName    = createField();
        JTextField txtEmail   = createField();
        JPasswordField txtPass = new JPasswordField();
        txtPass.setBackground(new Color(40, 40, 40));
        txtPass.setForeground(Color.WHITE);
        txtPass.setCaretColor(Color.WHITE);
        JTextField txtSubject = createField();
        JTextField txtRate    = createField();

        // Buttons
        JButton btnRegister = new JButton("Register");
        btnRegister.setBackground(new Color(149, 117, 205));
        btnRegister.setForeground(Color.WHITE);
        btnRegister.setFocusPainted(false);
        btnRegister.setBorderPainted(false);
        btnRegister.setFont(new Font("Arial", Font.BOLD, 14));
        btnRegister.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JButton btnBack = new JButton("Back");
        btnBack.setBackground(new Color(200, 50, 50));
        btnBack.setForeground(Color.WHITE);
        btnBack.setFocusPainted(false);
        btnBack.setBorderPainted(false);
        btnBack.setFont(new Font("Arial", Font.BOLD, 14));
        btnBack.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Register action
        btnRegister.addActionListener(e -> {
            String name    = txtName.getText().trim();
            String email   = txtEmail.getText().trim();
            String pass    = new String(txtPass.getPassword()).trim();
            String subject = txtSubject.getText().trim();
            String rate    = txtRate.getText().trim();

            if (name.isEmpty() || email.isEmpty() || pass.isEmpty() || subject.isEmpty() || rate.isEmpty()) {
                JOptionPane.showMessageDialog(null, "❌ Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                Connection con = DBConnection.getConnection();

                // Insert into Tutor table
                String tutorQuery = "INSERT INTO Tutor (name, email, password, subject_taught, hourly_rate) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement ps = con.prepareStatement(tutorQuery, PreparedStatement.RETURN_GENERATED_KEYS);
                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, pass);
                ps.setString(4, subject);
                ps.setDouble(5, Double.parseDouble(rate));
                ps.executeUpdate();

                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    int newTutorId = rs.getInt(1);
                    String subjectQuery = "INSERT INTO Subjects (subject_name, tutor_id) VALUES (?, ?)";
                    PreparedStatement ps2 = con.prepareStatement(subjectQuery);
                    ps2.setString(1, subject);
                    ps2.setInt(2, newTutorId);
                    ps2.executeUpdate();
                }
                con.close();

                JOptionPane.showMessageDialog(null, "✅ Tutor Registered Successfully!\n✅ Subject added automatically!", "Success", JOptionPane.INFORMATION_MESSAGE);
                dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "❌ Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnBack.addActionListener(e -> dispose());

        panel.add(title);
        panel.add(new JLabel());
        panel.add(lblName);    panel.add(txtName);
        panel.add(lblEmail);   panel.add(txtEmail);
        panel.add(lblPass);    panel.add(txtPass);
        panel.add(lblSubject); panel.add(txtSubject);
        panel.add(lblRate);    panel.add(txtRate);
        panel.add(btnRegister);panel.add(btnBack);

        add(panel);
        setVisible(true);
    }

    private JLabel createLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setForeground(Color.WHITE);
        lbl.setFont(new Font("Arial", Font.PLAIN, 13));
        return lbl;
    }

    private JTextField createField() {
        JTextField field = new JTextField();
        field.setBackground(new Color(40, 40, 40));
        field.setForeground(Color.WHITE);
        field.setCaretColor(Color.WHITE);
        return field;
    }
}
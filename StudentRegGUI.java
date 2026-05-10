import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class StudentRegGUI extends JFrame {

    public StudentRegGUI() {
        setTitle("TutorHub - Student Registration");
        setSize(450, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(7, 2, 10, 10));
        panel.setBackground(new Color(18, 18, 18));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JLabel title = new JLabel("Student Registration");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setForeground(new Color(149, 117, 205));

        JLabel lblName    = createLabel("Full Name:");
        JLabel lblEmail   = createLabel("Email:");
        JLabel lblPass    = createLabel("Password:");
        JLabel lblSubject = createLabel("Subject Needed:");
        JLabel lblBudget  = createLabel("Budget (PKR/hr):");

        JTextField txtName    = createField();
        JTextField txtEmail   = createField();
        JPasswordField txtPass = new JPasswordField();
        txtPass.setBackground(new Color(40, 40, 40));
        txtPass.setForeground(Color.WHITE);
        txtPass.setCaretColor(Color.WHITE);
        JTextField txtSubject = createField();
        JTextField txtBudget  = createField();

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

        btnRegister.addActionListener(e -> {
            String name    = txtName.getText().trim();
            String email   = txtEmail.getText().trim();
            String pass    = new String(txtPass.getPassword()).trim();
            String subject = txtSubject.getText().trim();
            String budget  = txtBudget.getText().trim();

            if (name.isEmpty() || email.isEmpty() || pass.isEmpty() || subject.isEmpty() || budget.isEmpty()) {
                JOptionPane.showMessageDialog(null, "❌ Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                Connection con = DBConnection.getConnection();
                String query = "INSERT INTO Students (name, email, password, subject_needed, budget) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, pass);
                ps.setString(4, subject);
                ps.setDouble(5, Double.parseDouble(budget));
                ps.executeUpdate();
                con.close();

                JOptionPane.showMessageDialog(null, "✅ Student Registered Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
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
        panel.add(lblBudget);  panel.add(txtBudget);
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
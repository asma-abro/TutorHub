import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.sql.*;

public class CheckStatusGUI extends JFrame {

    public CheckStatusGUI() {
        setTitle("TutorHub - Check Booking Status");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(18, 18, 18));

        // Top panel
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new GridLayout(3, 2, 10, 10));
        topPanel.setBackground(new Color(18, 18, 18));
        topPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel title = new JLabel("Check Booking Status");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setForeground(new Color(149, 117, 205));

        JLabel lblStudentId = new JLabel("Enter Your Student ID:");
        lblStudentId.setForeground(Color.WHITE);
        lblStudentId.setFont(new Font("Arial", Font.PLAIN, 13));

        JTextField txtStudentId = new JTextField();
        txtStudentId.setBackground(new Color(40, 40, 40));
        txtStudentId.setForeground(Color.WHITE);
        txtStudentId.setCaretColor(Color.WHITE);

        JButton btnCheck = new JButton("Check Status");
        btnCheck.setBackground(new Color(149, 117, 205));
        btnCheck.setForeground(Color.WHITE);
        btnCheck.setFocusPainted(false);
        btnCheck.setBorderPainted(false);
        btnCheck.setFont(new Font("Arial", Font.BOLD, 14));
        btnCheck.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JButton btnBack = new JButton("Back");
        btnBack.setBackground(new Color(200, 50, 50));
        btnBack.setForeground(Color.WHITE);
        btnBack.setFocusPainted(false);
        btnBack.setBorderPainted(false);
        btnBack.setFont(new Font("Arial", Font.BOLD, 14));
        btnBack.setCursor(new Cursor(Cursor.HAND_CURSOR));

        topPanel.add(title);
        topPanel.add(new JLabel());
        topPanel.add(lblStudentId); topPanel.add(txtStudentId);
        topPanel.add(btnCheck);     topPanel.add(btnBack);

        // Table
        String[] columns = {"Booking ID", "Student", "Tutor", "Subject", "Date", "Status"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model) {
            // Color rows based on status
            public Component prepareRenderer(TableCellRenderer renderer, int row, int col) {
                Component c = super.prepareRenderer(renderer, row, col);
                String status = (String) getValueAt(row, 5);
                if (status != null) {
                    if (status.equals("Confirmed")) {
                        c.setBackground(new Color(30, 80, 30));
                    } else if (status.equals("Cancelled")) {
                        c.setBackground(new Color(80, 30, 30));
                    } else {
                        c.setBackground(new Color(80, 70, 20));
                    }
                }
                c.setForeground(Color.WHITE);
                return c;
            }
        };

        table.setBackground(new Color(30, 30, 30));
        table.setForeground(Color.WHITE);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setRowHeight(25);
        table.getTableHeader().setBackground(new Color(149, 117, 205));
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        table.setGridColor(new Color(60, 60, 60));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBackground(new Color(18, 18, 18));
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 30, 20, 30));

        // Check action
        btnCheck.addActionListener(e -> {
            String studentId = txtStudentId.getText().trim();

            if (studentId.isEmpty()) {
                JOptionPane.showMessageDialog(null, "❌ Please enter your Student ID!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            model.setRowCount(0); // Clear table

            try {
                Connection con = DBConnection.getConnection();
                String query = "SELECT b.booking_id, s.name AS student, t.name AS tutor, " +
                               "sub.subject_name, b.booking_date, b.status " +
                               "FROM Booking b " +
                               "JOIN Students s ON b.student_id = s.student_id " +
                               "JOIN Tutor t ON b.tutor_id = t.tutor_id " +
                               "JOIN Subjects sub ON b.subject_id = sub.subject_id " +
                               "WHERE b.student_id = ?";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setInt(1, Integer.parseInt(studentId));
                ResultSet rs = ps.executeQuery();

                boolean found = false;
                while (rs.next()) {
                    found = true;
                    model.addRow(new Object[]{
                        rs.getInt("booking_id"),
                        rs.getString("student"),
                        rs.getString("tutor"),
                        rs.getString("subject_name"),
                        rs.getString("booking_date"),
                        rs.getString("status")
                    });
                }
                con.close();

                if (!found) {
                    JOptionPane.showMessageDialog(null, "❌ No bookings found for this Student ID!", "Not Found", JOptionPane.WARNING_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "❌ Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnBack.addActionListener(e -> dispose());

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        add(mainPanel);
        setVisible(true);
    }
}
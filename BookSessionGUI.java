import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.sql.*;

public class BookSessionGUI extends JFrame {

    public BookSessionGUI() {
        setTitle("TutorHub - Book a Session");
        setSize(600, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(18, 18, 18));

        // Top panel
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new GridLayout(6, 2, 10, 10));
        topPanel.setBackground(new Color(18, 18, 18));
        topPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel title = new JLabel("Book a Session");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setForeground(new Color(149, 117, 205));

        JLabel lblStudentId  = createLabel("Your Student ID:");
        JLabel lblTutorId    = createLabel("Tutor ID:");
        JLabel lblSubjectId  = createLabel("Subject ID:");
        JLabel lblDate       = createLabel("Booking Date (YYYY-MM-DD):");

        JTextField txtStudentId  = createField();
        JTextField txtTutorId    = createField();
        JTextField txtSubjectId  = createField();
        JTextField txtDate       = createField();

        JButton btnBook = new JButton("Book Session");
        btnBook.setBackground(new Color(149, 117, 205));
        btnBook.setForeground(Color.WHITE);
        btnBook.setFocusPainted(false);
        btnBook.setBorderPainted(false);
        btnBook.setFont(new Font("Arial", Font.BOLD, 14));
        btnBook.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JButton btnBack = new JButton("Back");
        btnBack.setBackground(new Color(200, 50, 50));
        btnBack.setForeground(Color.WHITE);
        btnBack.setFocusPainted(false);
        btnBack.setBorderPainted(false);
        btnBack.setFont(new Font("Arial", Font.BOLD, 14));
        btnBack.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Info label
        JLabel lblInfo = new JLabel("💡 Check the lists above for IDs before booking!");
        lblInfo.setForeground(new Color(149, 117, 205));
        lblInfo.setFont(new Font("Arial", Font.ITALIC, 11));

        topPanel.add(title);        topPanel.add(new JLabel());
        topPanel.add(lblStudentId); topPanel.add(txtStudentId);
        topPanel.add(lblTutorId);   topPanel.add(txtTutorId);
        topPanel.add(lblSubjectId); topPanel.add(txtSubjectId);
        topPanel.add(lblDate);      topPanel.add(txtDate);
        topPanel.add(btnBook);      topPanel.add(btnBack);

        // Tables panel to show students and tutors
        JPanel tablePanel = new JPanel();
        tablePanel.setLayout(new GridLayout(1, 2, 10, 0));
        tablePanel.setBackground(new Color(18, 18, 18));
        tablePanel.setBorder(BorderFactory.createEmptyBorder(0, 30, 20, 30));

        // Students table
        String[] stuCols = {"ID", "Student Name"};
        DefaultTableModel stuModel = new DefaultTableModel(stuCols, 0);
        JTable stuTable = createTable(stuModel);
        JScrollPane stuScroll = new JScrollPane(stuTable);
        stuScroll.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(149, 117, 205)),
            "Students", 0, 0,
            new Font("Arial", Font.BOLD, 12),
            new Color(149, 117, 205)));
        stuScroll.setBackground(new Color(18, 18, 18));

        // Tutors table
        String[] tutCols = {"ID", "Tutor Name", "Subject"};
        DefaultTableModel tutModel = new DefaultTableModel(tutCols, 0);
        JTable tutTable = createTable(tutModel);
        JScrollPane tutScroll = new JScrollPane(tutTable);
        tutScroll.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(149, 117, 205)),
            "Tutors", 0, 0,
            new Font("Arial", Font.BOLD, 12),
            new Color(149, 117, 205)));
        tutScroll.setBackground(new Color(18, 18, 18));

        // Load students
        try {
            Connection con = DBConnection.getConnection();
            ResultSet rs = con.createStatement().executeQuery("SELECT student_id, name FROM Students");
            while (rs.next()) {
                stuModel.addRow(new Object[]{rs.getInt("student_id"), rs.getString("name")});
            }
            con.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Load tutors
        try {
            Connection con = DBConnection.getConnection();
            ResultSet rs = con.createStatement().executeQuery("SELECT tutor_id, name, subject_taught FROM Tutor");
            while (rs.next()) {
                tutModel.addRow(new Object[]{
                    rs.getInt("tutor_id"),
                    rs.getString("name"),
                    rs.getString("subject_taught")
                });
            }
            con.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        tablePanel.add(stuScroll);
        tablePanel.add(tutScroll);

        // Book action
        btnBook.addActionListener(e -> {
            String studentId = txtStudentId.getText().trim();
            String tutorId   = txtTutorId.getText().trim();
            String subjectId = txtSubjectId.getText().trim();
            String date      = txtDate.getText().trim();

            if (studentId.isEmpty() || tutorId.isEmpty() || subjectId.isEmpty() || date.isEmpty()) {
                JOptionPane.showMessageDialog(null, "❌ Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                Connection con = DBConnection.getConnection();
                String query = "INSERT INTO Booking (student_id, tutor_id, subject_id, booking_date, status) VALUES (?, ?, ?, ?, 'Pending')";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setInt(1, Integer.parseInt(studentId));
                ps.setInt(2, Integer.parseInt(tutorId));
                ps.setInt(3, Integer.parseInt(subjectId));
                ps.setString(4, date);
                ps.executeUpdate();
                con.close();

                JOptionPane.showMessageDialog(null, "✅ Session Booked Successfully!\nStatus: Pending", "Success", JOptionPane.INFORMATION_MESSAGE);
                dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "❌ Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnBack.addActionListener(e -> dispose());

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(tablePanel, BorderLayout.CENTER);

        add(mainPanel);
        setVisible(true);
    }

    private JTable createTable(DefaultTableModel model) {
        JTable table = new JTable(model);
        table.setBackground(new Color(30, 30, 30));
        table.setForeground(Color.WHITE);
        table.setFont(new Font("Arial", Font.PLAIN, 12));
        table.setRowHeight(22);
        table.getTableHeader().setBackground(new Color(149, 117, 205));
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        table.setGridColor(new Color(60, 60, 60));
        return table;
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
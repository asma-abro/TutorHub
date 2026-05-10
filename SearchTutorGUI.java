import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.sql.*;

public class SearchTutorGUI extends JFrame {

    public SearchTutorGUI() {
        setTitle("TutorHub - Search Tutor");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(18, 18, 18));

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new GridLayout(4, 2, 10, 10));
        topPanel.setBackground(new Color(18, 18, 18));
        topPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel title = new JLabel("Search Tutor by Subject & Budget");
        title.setFont(new Font("Arial", Font.BOLD, 16));
        title.setForeground(new Color(149, 117, 205));

        JLabel lblSubject = new JLabel("Enter Subject:");
        lblSubject.setForeground(Color.WHITE);
        lblSubject.setFont(new Font("Arial", Font.PLAIN, 13));

        JLabel lblBudget = new JLabel("Enter Your Budget (PKR/hour):");
        lblBudget.setForeground(Color.WHITE);
        lblBudget.setFont(new Font("Arial", Font.PLAIN, 13));

        JTextField txtSubject = new JTextField();
        txtSubject.setBackground(new Color(40, 40, 40));
        txtSubject.setForeground(Color.WHITE);
        txtSubject.setCaretColor(Color.WHITE);

        JTextField txtBudget = new JTextField();
        txtBudget.setBackground(new Color(40, 40, 40));
        txtBudget.setForeground(Color.WHITE);
        txtBudget.setCaretColor(Color.WHITE);

        JButton btnSearch = new JButton("Search");
        btnSearch.setBackground(new Color(149, 117, 205));
        btnSearch.setForeground(Color.WHITE);
        btnSearch.setFocusPainted(false);
        btnSearch.setBorderPainted(false);
        btnSearch.setFont(new Font("Arial", Font.BOLD, 14));
        btnSearch.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JButton btnBack = new JButton("Back");
        btnBack.setBackground(new Color(200, 50, 50));
        btnBack.setForeground(Color.WHITE);
        btnBack.setFocusPainted(false);
        btnBack.setBorderPainted(false);
        btnBack.setFont(new Font("Arial", Font.BOLD, 14));
        btnBack.setCursor(new Cursor(Cursor.HAND_CURSOR));

        topPanel.add(title);
        topPanel.add(new JLabel());
        topPanel.add(lblSubject);  topPanel.add(txtSubject);
        topPanel.add(lblBudget);   topPanel.add(txtBudget);
        topPanel.add(btnSearch);   topPanel.add(btnBack);

        String[] columns = {"Tutor ID", "Tutor Name", "Subject", "Rate/Hour (PKR)"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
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

        btnSearch.addActionListener(e -> {
            String subject = txtSubject.getText().trim();
            String budget  = txtBudget.getText().trim();

            if (subject.isEmpty() || budget.isEmpty()) {
                JOptionPane.showMessageDialog(null, "❌ Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            model.setRowCount(0); // Clear table

            try {
                Connection con = DBConnection.getConnection();
                String query = "SELECT t.tutor_id, t.name, t.subject_taught, t.hourly_rate " +
                               "FROM Tutor t JOIN Subjects s ON t.tutor_id = s.tutor_id " +
                               "WHERE LOWER(t.subject_taught) = LOWER(?) AND t.hourly_rate <= ?";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setString(1, subject);
                ps.setDouble(2, Double.parseDouble(budget));
                ResultSet rs = ps.executeQuery();

                boolean found = false;
                while (rs.next()) {
                    found = true;
                    model.addRow(new Object[]{
                        rs.getInt("tutor_id"),
                        rs.getString("name"),
                        rs.getString("subject_taught"),
                        "PKR " + rs.getDouble("hourly_rate")
                    });
                }
                con.close();

                if (!found) {
                    JOptionPane.showMessageDialog(null, "❌ No tutors found for your subject and budget!", "Not Found", JOptionPane.WARNING_MESSAGE);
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
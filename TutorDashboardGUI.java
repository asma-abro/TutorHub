import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.sql.*;

public class TutorDashboardGUI extends JFrame {

    private int tutorId;
    private DefaultTableModel model;

    public TutorDashboardGUI(int tutorId, String tutorName) {
        this.tutorId = tutorId;

        setTitle("TutorHub - Dashboard: " + tutorName);
        setSize(750, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(18, 18, 18));

        // Top panel
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        topPanel.setBackground(new Color(18, 18, 18));
        topPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 10, 30));

        JLabel title = new JLabel("Welcome, " + tutorName + " — Your Bookings");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setForeground(new Color(149, 117, 205));
        topPanel.add(title);

        // Table
        String[] columns = {"Booking ID", "Student Name", "Subject", "Date", "Status"};
        model = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };

        JTable table = new JTable(model) {
            public Component prepareRenderer(TableCellRenderer renderer, int row, int col) {
                Component c = super.prepareRenderer(renderer, row, col);
                String status = (String) getValueAt(row, 4);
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
        table.setSelectionBackground(new Color(100, 80, 160));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBackground(new Color(18, 18, 18));
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 30, 10, 30));

        // Bottom buttons panel
        JPanel btnPanel = new JPanel();
        btnPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));
        btnPanel.setBackground(new Color(18, 18, 18));

        JButton btnConfirm = new JButton("✅ Confirm Booking");
        btnConfirm.setBackground(new Color(30, 130, 30));
        btnConfirm.setForeground(Color.WHITE);
        btnConfirm.setFocusPainted(false);
        btnConfirm.setBorderPainted(false);
        btnConfirm.setFont(new Font("Arial", Font.BOLD, 14));
        btnConfirm.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JButton btnCancel = new JButton("❌ Cancel Booking");
        btnCancel.setBackground(new Color(200, 50, 50));
        btnCancel.setForeground(Color.WHITE);
        btnCancel.setFocusPainted(false);
        btnCancel.setBorderPainted(false);
        btnCancel.setFont(new Font("Arial", Font.BOLD, 14));
        btnCancel.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JButton btnRefresh = new JButton("🔄 Refresh");
        btnRefresh.setBackground(new Color(50, 100, 180));
        btnRefresh.setForeground(Color.WHITE);
        btnRefresh.setFocusPainted(false);
        btnRefresh.setBorderPainted(false);
        btnRefresh.setFont(new Font("Arial", Font.BOLD, 14));
        btnRefresh.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JButton btnLogout = new JButton("🚪 Logout");
        btnLogout.setBackground(new Color(80, 80, 80));
        btnLogout.setForeground(Color.WHITE);
        btnLogout.setFocusPainted(false);
        btnLogout.setBorderPainted(false);
        btnLogout.setFont(new Font("Arial", Font.BOLD, 14));
        btnLogout.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Confirm action
        btnConfirm.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(null, "⚠️ Please select a booking first!", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int bookingId = (int) model.getValueAt(selectedRow, 0);
            updateBookingStatus(bookingId, "Confirmed");
            loadBookings();
        });

        // Cancel action
        btnCancel.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(null, "⚠️ Please select a booking first!", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int bookingId = (int) model.getValueAt(selectedRow, 0);
            updateBookingStatus(bookingId, "Cancelled");
            loadBookings();
        });

        // Refresh action
        btnRefresh.addActionListener(e -> loadBookings());

        // Logout action
        btnLogout.addActionListener(e -> {
            JOptionPane.showMessageDialog(null, "👋 Logged out successfully!");
            dispose();
        });

        btnPanel.add(btnConfirm);
        btnPanel.add(btnCancel);
        btnPanel.add(btnRefresh);
        btnPanel.add(btnLogout);

        // Load bookings
        loadBookings();

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(btnPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
    }

    // Load bookings for this tutor
    private void loadBookings() {
        model.setRowCount(0);
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT b.booking_id, s.name AS student, " +
                          "sub.subject_name, b.booking_date, b.status " +
                          "FROM Booking b " +
                          "JOIN Students s ON b.student_id = s.student_id " +
                          "JOIN Subjects sub ON b.subject_id = sub.subject_id " +
                          "WHERE b.tutor_id = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, tutorId);
            ResultSet rs = ps.executeQuery();

            boolean found = false;
            while (rs.next()) {
                found = true;
                model.addRow(new Object[]{
                    rs.getInt("booking_id"),
                    rs.getString("student"),
                    rs.getString("subject_name"),
                    rs.getString("booking_date"),
                    rs.getString("status")
                });
            }
            con.close();

            if (!found) {
                JOptionPane.showMessageDialog(null, "📋 No bookings found yet!", "Info", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "❌ Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Update booking status
    private void updateBookingStatus(int bookingId, String status) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "UPDATE Booking SET status = ? WHERE booking_id = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, status);
            ps.setInt(2, bookingId);
            ps.executeUpdate();
            con.close();
            JOptionPane.showMessageDialog(null, "✅ Booking " + status + " Successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "❌ Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
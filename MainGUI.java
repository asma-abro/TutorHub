import javax.swing.*;
import java.awt.*;

public class MainGUI extends JFrame {

    public MainGUI() {
        setTitle("TutorHub - Your Personal Tutoring System");
        setSize(500, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(18, 18, 18));

        // Title panel
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(18, 18, 18));
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("TutorHub");
        title.setFont(new Font("Arial", Font.BOLD, 36));
        title.setForeground(new Color(149, 117, 205));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Your Personal Tutoring System");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(Color.WHITE);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        titlePanel.add(Box.createVerticalStrut(30));
        titlePanel.add(title);
        titlePanel.add(Box.createVerticalStrut(5));
        titlePanel.add(subtitle);
        titlePanel.add(Box.createVerticalStrut(30));

        // Buttons panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(7, 1, 10, 10));
        buttonPanel.setBackground(new Color(18, 18, 18));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 60, 40, 60));

        // Create buttons
        JButton btnRegisterStudent = createButton("1.  Register as Student",             new Color(149, 117, 205));
        JButton btnRegisterTutor   = createButton("2.  Register as Tutor",               new Color(149, 117, 205));
        JButton btnSearchTutor     = createButton("3.  Search Tutor by Subject & Budget", new Color(149, 117, 205));
        JButton btnBookSession     = createButton("4.  Book a Session",                   new Color(149, 117, 205));
        JButton btnCheckStatus     = createButton("5.  Check Booking Status",             new Color(149, 117, 205));
        JButton btnTutorLogin      = createButton("6.  Tutor Login (Confirm/Cancel)",     new Color(50, 130, 180));
        JButton btnExit            = createButton("0.  Exit",                             new Color(200, 50, 50));

        // Add action listeners
        btnRegisterStudent.addActionListener(e -> new StudentRegGUI());
        btnRegisterTutor.addActionListener(e -> new TutorRegGUI());
        btnSearchTutor.addActionListener(e -> new SearchTutorGUI());
        btnBookSession.addActionListener(e -> new BookSessionGUI());
        btnCheckStatus.addActionListener(e -> new CheckStatusGUI());
        btnTutorLogin.addActionListener(e -> new TutorLoginGUI());
        btnExit.addActionListener(e -> {
            JOptionPane.showMessageDialog(null, "Thank you for using TutorHub!\nGoodbye!");
            System.exit(0);
        });

        // Add buttons to panel
        buttonPanel.add(btnRegisterStudent);
        buttonPanel.add(btnRegisterTutor);
        buttonPanel.add(btnSearchTutor);
        buttonPanel.add(btnBookSession);
        buttonPanel.add(btnCheckStatus);
        buttonPanel.add(btnTutorLogin);
        buttonPanel.add(btnExit);

        mainPanel.add(titlePanel, BorderLayout.NORTH);
        mainPanel.add(buttonPanel, BorderLayout.CENTER);

        add(mainPanel);
        setVisible(true);
    }

    private JButton createButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainGUI());
    }
}
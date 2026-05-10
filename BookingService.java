import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class BookingService {

    public static void bookSession() {
        Scanner sc = new Scanner(System.in);

        System.out.println("\n===== Book a Session =====");
        System.out.print("Enter your Student ID: ");
        int studentId = sc.nextInt();

        System.out.print("Enter Tutor ID you want to book: ");
        int tutorId = sc.nextInt();

        System.out.print("Enter Subject ID: ");
        int subjectId = sc.nextInt();

        System.out.print("Enter booking date (YYYY-MM-DD): ");
        String date = sc.next();

        String query = "INSERT INTO Booking (student_id, tutor_id, subject_id, booking_date, status) VALUES (?, ?, ?, ?, 'Pending')";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, studentId);
            ps.setInt(2, tutorId);
            ps.setInt(3, subjectId);
            ps.setString(4, date);

            int result = ps.executeUpdate();
            if (result > 0) {
                System.out.println("Session Booked Successfully! Status: Pending");
            }
            con.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void checkStatus() {
        Scanner sc = new Scanner(System.in);

        System.out.println("\n===== Check Booking Status =====");
        System.out.print("Enter your Student ID: ");
        int studentId = sc.nextInt();

        String query = "SELECT b.booking_id, s.name AS student, t.name AS tutor, " +
                      "sub.subject_name, b.booking_date, b.status " +
                      "FROM Booking b " +
                      "JOIN Students s ON b.student_id = s.student_id " +
                      "JOIN Tutor t ON b.tutor_id = t.tutor_id " +
                      "JOIN Subjects sub ON b.subject_id = sub.subject_id " +
                      "WHERE b.student_id = ?";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n--- Your Bookings ---");
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.println("Booking ID  : " + rs.getInt("booking_id"));
                System.out.println("Student     : " + rs.getString("student"));
                System.out.println("Tutor       : " + rs.getString("tutor"));
                System.out.println("Subject     : " + rs.getString("subject_name"));
                System.out.println("Date        : " + rs.getString("booking_date"));
                System.out.println("Status      : " + rs.getString("status"));
                System.out.println("------------------------");
            }
            if (!found) {
                System.out.println("No bookings found for this Student ID.");
            }
            con.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

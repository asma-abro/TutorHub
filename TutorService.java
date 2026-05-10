import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class TutorService {

    public static void registerTutor() {
        Scanner sc = new Scanner(System.in);

        System.out.println("\n===== Tutor Registration =====");
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your email: ");
        String email = sc.nextLine();

        System.out.print("Enter your password: ");
        String password = sc.nextLine();

        System.out.print("Enter subject you teach: ");
        String subject = sc.nextLine();

        System.out.print("Enter your hourly rate (in PKR): ");
        double rate = sc.nextDouble();

        try {
            Connection con = DBConnection.getConnection();

            String tutorQuery = "INSERT INTO Tutor (name, email, password, subject_taught, hourly_rate) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(tutorQuery, PreparedStatement.RETURN_GENERATED_KEYS);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);
            ps.setString(4, subject);
            ps.setDouble(5, rate);

            int result = ps.executeUpdate();

            if (result > 0) {
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    int newTutorId = rs.getInt(1);

                    String subjectQuery = "INSERT INTO Subjects (subject_name, tutor_id) VALUES (?, ?)";
                    PreparedStatement ps2 = con.prepareStatement(subjectQuery);
                    ps2.setString(1, subject);
                    ps2.setInt(2, newTutorId);
                    ps2.executeUpdate();

                    System.out.println("✅ Tutor Registered Successfully!");
                    System.out.println("✅ Subject '" + subject + "' added to Subjects table automatically!");
                }
            }
            con.close();
        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    public static void searchTutor() {
        Scanner sc = new Scanner(System.in);

        System.out.println("\n===== Search Tutor =====");
        System.out.print("Enter subject you need: ");
        String subject = sc.nextLine();

        System.out.print("Enter your budget (per hour in PKR): ");
        double budget = sc.nextDouble();

        String query = "SELECT t.tutor_id, t.name, t.subject_taught, t.hourly_rate " +
                      "FROM Tutor t " +
                      "JOIN Subjects s ON t.tutor_id = s.tutor_id " +
                      "WHERE t.subject_taught = ? AND t.hourly_rate <= ?";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, subject);
            ps.setDouble(2, budget);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n+-----+----------------------+------------------+------------+");
            System.out.println("| ID  | Tutor Name           | Subject          | Rate/Hour  |");
            System.out.println("+-----+----------------------+------------------+------------+");

            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.printf("| %-3d | %-20s | %-16s | PKR %-6.0f |\n",
                    rs.getInt("tutor_id"),
                    rs.getString("name"),
                    rs.getString("subject_taught"),
                    rs.getDouble("hourly_rate"));
            }
            System.out.println("+-----+----------------------+------------------+------------+");

            if (!found) {
                System.out.println("❌ No tutors found for your subject and budget.");
            }
            con.close();
        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
}
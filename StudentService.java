import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class StudentService {

    public static void registerStudent() {
        Scanner sc = new Scanner(System.in);

        System.out.println("\n===== Student Registration =====");
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your email: ");
        String email = sc.nextLine();

        System.out.print("Enter your password: ");
        String password = sc.nextLine();

        System.out.print("Enter subject you need help in: ");
        String subject = sc.nextLine();

        System.out.print("Enter your budget (per hour in PKR): ");
        double budget = sc.nextDouble();

        String query = "INSERT INTO Students (name, email, password, subject_needed, budget) VALUES (?, ?, ?, ?, ?)";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);
            ps.setString(4, subject);
            ps.setDouble(5, budget);

            int result = ps.executeUpdate();
            if (result > 0) {
                System.out.println("Student Registered Successfully!");
            }
            con.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
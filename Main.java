import java.sql.*;
import java.util.Scanner;

public class Main {

    static void showTutors() {
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT tutor_id, name, subject_taught, hourly_rate FROM Tutor";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);
            System.out.println("\n+-----+----------------------+------------------+------------+");
            System.out.println("| ID  | Tutor Name           | Subject          | Rate/Hour  |");
            System.out.println("+-----+----------------------+------------------+------------+");
            while (rs.next()) {
                System.out.printf("| %-3d | %-20s | %-16s | PKR %-6.0f |\n",
                    rs.getInt("tutor_id"),
                    rs.getString("name"),
                    rs.getString("subject_taught"),
                    rs.getDouble("hourly_rate"));
            }
            System.out.println("+-----+----------------------+------------------+------------+");
            con.close();
        } catch (Exception e) {
            System.out.println("Error loading tutors: " + e.getMessage());
        }
    }

    static void showSubjects() {
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT s.subject_id, s.subject_name, t.name FROM Subjects s JOIN Tutor t ON s.tutor_id = t.tutor_id";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);
            System.out.println("\n+-----+------------------+----------------------+");
            System.out.println("| ID  | Subject          | Tutor Name           |");
            System.out.println("+-----+------------------+----------------------+");
            while (rs.next()) {
                System.out.printf("| %-3d | %-16s | %-20s |\n",
                    rs.getInt("subject_id"),
                    rs.getString("subject_name"),
                    rs.getString("name"));
            }
            System.out.println("+-----+------------------+----------------------+");
            con.close();
        } catch (Exception e) {
            System.out.println("Error loading subjects: " + e.getMessage());
        }
    }

    static void showStudents() {
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT student_id, name, subject_needed, budget FROM Students";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);
            System.out.println("\n+-----+----------------------+------------------+------------+");
            System.out.println("| ID  | Student Name         | Subject Needed   | Budget     |");
            System.out.println("+-----+----------------------+------------------+------------+");
            while (rs.next()) {
                System.out.printf("| %-3d | %-20s | %-16s | PKR %-6.0f |\n",
                    rs.getInt("student_id"),
                    rs.getString("name"),
                    rs.getString("subject_needed"),
                    rs.getDouble("budget"));
            }
            System.out.println("+-----+----------------------+------------------+------------+");
            con.close();
        } catch (Exception e) {
            System.out.println("Error loading students: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║       WELCOME TO TUTORHUB            ║");
        System.out.println("║   Your Personal Tutoring System      ║");
        System.out.println("╚══════════════════════════════════════╝");

        do {
            System.out.println("\n====== AVAILABLE TUTORS ======");
            showTutors();

            System.out.println("\n====== AVAILABLE SUBJECTS ======");
            showSubjects();

            System.out.println("\n====== REGISTERED STUDENTS ======");
            showStudents();

            System.out.println("\n╔══════════════════════════════════════╗");
            System.out.println("║             MAIN MENU                ║");
            System.out.println("╠══════════════════════════════════════╣");
            System.out.println("║  1. Register as Student              ║");
            System.out.println("║  2. Register as Tutor                ║");
            System.out.println("║  3. Search Tutor by Subject & Budget ║");
            System.out.println("║  4. Book a Session                   ║");
            System.out.println("║  5. Check Booking Status             ║");
            System.out.println("║  0. Exit                             ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.print("👉 Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\n📝 Registering as Student...");
                    StudentService.registerStudent();
                    break;
                case 2:
                    System.out.println("\n📝 Registering as Tutor...");
                    TutorService.registerTutor();
                    break;
                case 3:
                    System.out.println("\n🔍 Searching Tutor...");
                    TutorService.searchTutor();
                    break;
                case 4:
                    System.out.println("\n📅 Booking a Session...");
                    BookingService.bookSession();
                    break;
                case 5:
                    System.out.println("\n📋 Checking Booking Status...");
                    BookingService.checkStatus();
                    break;
                case 0:
                    System.out.println("\n╔══════════════════════════════════════╗");
                    System.out.println("║  Thank you for using TutorHub!       ║");
                    System.out.println("║  Goodbye! Have a great day!          ║");
                    System.out.println("╚══════════════════════════════════════╝");
                    break;
                default:
                    System.out.println("❌ Invalid choice! Enter a number 0-5.");
            }
        } while (choice != 0);

        sc.close();
    }
}
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class JDBC_CRUD {
    private static final String URL = "jdbc:mysql://localhost:3306/mydb";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    public static void main(String[] args) {
        try (
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
            Scanner sc = new Scanner(System.in);
        ) {
            System.out.println("Connected to MySQL successfully!");

            while (true) {
                System.out.println("\n--- CRUD MENU ---");
                System.out.println("1. Create (Insert Student)");
                System.out.println("2. Read (View All Students)");
                System.out.println("3. Update (Edit Student Course)");
                System.out.println("4. Delete (Remove Student)");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        createStudent(con, sc);
                        break;
                    case 2:
                        readStudents(con);
                        break;
                    case 3:
                        updateStudent(con, sc);
                        break;
                    case 4:
                        deleteStudent(con, sc);
                        break;
                    case 5:
                        System.out.println("Exiting...");
                        return;
                    default:
                        System.out.println("Invalid choice.");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // CREATE
    private static void createStudent(Connection con, Scanner sc) throws Exception {
        System.out.print("Enter student name: ");
        String name = sc.nextLine();
        System.out.print("Enter course: ");
        String course = sc.nextLine();

        String sql = "INSERT INTO students (name, course) VALUES (?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, course);
            int rows = ps.executeUpdate();
            System.out.println(rows + " student(s) inserted.");
        }
    }

    private static void readStudents(Connection con) throws Exception {
        String sql = "SELECT id, name, course FROM students";
        try (
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sql)
        ) {
            System.out.println("\nID | Name | Course");
            System.out.println("------------------------");
            boolean hasRows = false;
            while (rs.next()) {
                hasRows = true;
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getString("course")
                );
            } 
            if (!hasRows) {
                System.out.println("No records found.");
            }
        }
    }

    private static void updateStudent(Connection con, Scanner sc) throws Exception {
        System.out.print("Enter student ID to update: ");
        int id = sc.nextInt();
        sc.nextLine(); 
        System.out.print("Enter new course: ");
        String newCourse = sc.nextLine();

        String sql = "UPDATE students SET course = ? WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, newCourse);
            ps.setInt(2, id);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Student updated successfully.");
            } else {
                System.out.println("No student found with ID " + id);
            }
        }
    }

    // DELETE
    private static void deleteStudent(Connection con, Scanner sc) throws Exception {
        System.out.print("Enter student ID to delete: ");
        int id = sc.nextInt();
        sc.nextLine();

        String sql = "DELETE FROM students WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Student deleted successfully.");
            } else {
                System.out.println("No student found with ID " + id);
            }
        }
    }
}
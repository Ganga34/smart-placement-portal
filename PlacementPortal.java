import java.sql.*;
import java.util.Scanner;

public class PlacementPortal {
    static final String URL = "jdbc:mysql://localhost:3306/placement_portal";
    static final String USER = "root";
    static final String PASS = "YOUR_MYSQL_PASSWORD"; // Replace with your MySQL root password
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection(URL, USER, PASS)) {
            System.out.println("Database Connected Successfully!");
            while (true) {
                System.out.println("\n===== Smart Placement Portal =====");
                System.out.println("1. Register Student");
                System.out.println("2. Register Company");
                System.out.println("3. Post Job");
                System.out.println("4. View Jobs");
                System.out.println("5. Apply for Job");
                System.out.println("6. View Applications");
                System.out.println("7. Exit");
                System.out.print("Enter your choice: ");
                int choice = Integer.parseInt(sc.nextLine());

                if (choice == 1) registerStudent(con);
                else if (choice == 2) registerCompany(con);
                else if (choice == 3) postJob(con);
                else if (choice == 4) viewJobs(con);
                else if (choice == 5) applyJob(con);
                else if (choice == 6) viewApplications(con);
                else if (choice == 7) { System.out.println("Thank you!"); break; }
                else System.out.println("Invalid choice!");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void registerStudent(Connection con) throws Exception {
        System.out.print("Student Name: "); String name = sc.nextLine();
        System.out.print("Email: "); String email = sc.nextLine();
        System.out.print("Password: "); String pass = sc.nextLine();
        System.out.print("Branch: "); String branch = sc.nextLine();
        System.out.print("CGPA: "); double cgpa = Double.parseDouble(sc.nextLine());
        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO students(name,email,password,branch,cgpa) VALUES(?,?,?,?,?)");
        ps.setString(1, name); ps.setString(2, email); ps.setString(3, pass);
        ps.setString(4, branch); ps.setDouble(5, cgpa);
        ps.executeUpdate();
        System.out.println("Student Registered Successfully!");
    }

    static void registerCompany(Connection con) throws Exception {
        System.out.print("Company Name: "); String name = sc.nextLine();
        System.out.print("Email: "); String email = sc.nextLine();
        System.out.print("Password: "); String pass = sc.nextLine();
        System.out.print("Location: "); String loc = sc.nextLine();
        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO companies(name,email,password,location) VALUES(?,?,?,?)");
        ps.setString(1, name); ps.setString(2, email);
        ps.setString(3, pass); ps.setString(4, loc);
        ps.executeUpdate();
        System.out.println("Company Registered Successfully!");
    }

    static void postJob(Connection con) throws Exception {
        viewCompanies(con);
        System.out.print("Enter Company ID: "); int cid = Integer.parseInt(sc.nextLine());
        System.out.print("Job Title: "); String title = sc.nextLine();
        System.out.print("Description: "); String desc = sc.nextLine();
        System.out.print("Salary: "); String salary = sc.nextLine();
        System.out.print("Last Date (YYYY-MM-DD): "); String date = sc.nextLine();
        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO jobs(company_id,title,description,salary,last_date) VALUES(?,?,?,?,?)");
        ps.setInt(1, cid); ps.setString(2, title); ps.setString(3, desc);
        ps.setString(4, salary); ps.setDate(5, Date.valueOf(date));
        ps.executeUpdate();
        System.out.println("Job Posted Successfully!");
    }

    static void viewCompanies(Connection con) throws Exception {
        ResultSet rs = con.createStatement().executeQuery("SELECT * FROM companies");
        System.out.println("\n--- Companies ---");
        while (rs.next())
            System.out.println(rs.getInt("id") + " | " + rs.getString("name") + " | " + rs.getString("location"));
    }

    static void viewJobs(Connection con) throws Exception {
        ResultSet rs = con.createStatement().executeQuery(
            "SELECT j.id, j.title, c.name, j.salary, j.last_date FROM jobs j JOIN companies c ON j.company_id=c.id");
        System.out.println("\n--- Available Jobs ---");
        while (rs.next())
            System.out.println(rs.getInt(1) + " | " + rs.getString(2) + " | " + rs.getString(3)
                + " | " + rs.getString(4) + " | Last Date: " + rs.getDate(5));
    }

    static void applyJob(Connection con) throws Exception {
        System.out.print("Enter Student ID: "); int sid = Integer.parseInt(sc.nextLine());
        viewJobs(con);
        System.out.print("Enter Job ID: "); int jid = Integer.parseInt(sc.nextLine());
        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO applications(student_id,job_id) VALUES(?,?)");
        ps.setInt(1, sid); ps.setInt(2, jid);
        ps.executeUpdate();
        System.out.println("Applied Successfully!");
    }

    static void viewApplications(Connection con) throws Exception {
        ResultSet rs = con.createStatement().executeQuery(
            "SELECT a.id, s.name, j.title, c.name, a.status FROM applications a " +
            "JOIN students s ON a.student_id=s.id JOIN jobs j ON a.job_id=j.id " +
            "JOIN companies c ON j.company_id=c.id");
        System.out.println("\n--- Applications ---");
        while (rs.next())
            System.out.println(rs.getInt(1) + " | " + rs.getString(2) + " applied for "
                + rs.getString(3) + " at " + rs.getString(4) + " | " + rs.getString(5));
    }
}
import java.sql.*;
import java.util.Scanner;

public class PlacementPortal {
    static final String URL = "jdbc:mysql://localhost:3306/placement_portal";
    static final String USER = "root";
    static final String PASS = "YOUR_MYSQL_PASSWORD";

    static Connection con;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        try {
            con = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("Database Connected Successfully!");

            int choice;
            do {
                System.out.println("\n===== Smart Placement Portal =====");
                System.out.println("1. Register Student");
                System.out.println("2. Register Company");
                System.out.println("3. Post Job");
                System.out.println("4. View Jobs");
                System.out.println("5. Apply for Job");
                System.out.println("6. View Applications");
                System.out.println("7. Exit");
                System.out.print("Enter your choice: ");
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1: registerStudent(); break;
                    case 2: registerCompany(); break;
                    case 3: postJob(); break;
                    case 4: viewJobs(); break;
                    case 5: applyForJob(); break;
                    case 6: viewApplications(); break;
                    case 7: System.out.println("Thank you!"); break;
                    default: System.out.println("Invalid choice. Please try again.");
                }
            } while (choice != 7);

            con.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void registerStudent() {
        try {
            System.out.print("Student Name: ");
            String name = sc.nextLine();
            System.out.print("Email: ");
            String email = sc.nextLine();
            System.out.print("Password: ");
            String password = sc.nextLine();
            System.out.print("Branch: ");
            String branch = sc.nextLine();
            System.out.print("CGPA: ");
            double cgpa = Double.parseDouble(sc.nextLine());

            String sql = "INSERT INTO students(name, email, password, branch, cgpa) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);
            ps.setString(4, branch);
            ps.setDouble(5, cgpa);
            ps.executeUpdate();
            System.out.println("Student Registered Successfully!");
        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("This email is already registered. Please use another email.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void registerCompany() {
        try {
            System.out.print("Company Name: ");
            String name = sc.nextLine();
            System.out.print("Email: ");
            String email = sc.nextLine();
            System.out.print("Location: ");
            String location = sc.nextLine();

            String sql = "INSERT INTO companies(name, email, location) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, location);
            ps.executeUpdate();
            System.out.println("Company Registered Successfully!");
        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("This company email is already registered.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void postJob() {
        try {
            System.out.print("Enter Company ID: ");
            int companyId = Integer.parseInt(sc.nextLine());
            System.out.print("Job Title: ");
            String title = sc.nextLine();
            System.out.print("Salary: ");
            double salary = Double.parseDouble(sc.nextLine());
            System.out.print("Last Date (YYYY-MM-DD): ");
            String lastDate = sc.nextLine();

            String sql = "INSERT INTO jobs(company_id, title, salary, last_date) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, companyId);
            ps.setString(2, title);
            ps.setDouble(3, salary);
            ps.setString(4, lastDate);
            ps.executeUpdate();
            System.out.println("Job Posted Successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void viewJobs() {
        try {
            String sql = "SELECT jobs.id, jobs.title, companies.name, jobs.salary, jobs.last_date " +
                         "FROM jobs JOIN companies ON jobs.company_id = companies.id";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            System.out.println("\n--- Available Jobs ---");
            while (rs.next()) {
                System.out.println(rs.getInt(1) + " | " + rs.getString(2) + " | " +
                                   rs.getString(3) + " | " + rs.getDouble(4) +
                                   " | Last Date: " + rs.getDate(5));
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void applyForJob() {
        try {
            System.out.print("Enter Student ID: ");
            int studentId = Integer.parseInt(sc.nextLine());
            viewJobs();
            System.out.print("Enter Job ID: ");
            int jobId = Integer.parseInt(sc.nextLine());

            String checkSql = "SELECT * FROM applications WHERE student_id = ? AND job_id = ?";
            PreparedStatement check = con.prepareStatement(checkSql);
            check.setInt(1, studentId);
            check.setInt(2, jobId);
            ResultSet rs = check.executeQuery();

            if (rs.next()) {
                System.out.println("You have already applied for this job.");
                return;
            }

            String sql = "INSERT INTO applications(student_id, job_id, status) VALUES (?, ?, 'Applied')";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, studentId);
            ps.setInt(2, jobId);
            ps.executeUpdate();
            System.out.println("Applied Successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static void viewApplications() {
        try {
            String sql = "SELECT applications.id, students.name, jobs.title, companies.name, applications.status " +
                         "FROM applications " +
                         "JOIN students ON applications.student_id = students.id " +
                         "JOIN jobs ON applications.job_id = jobs.id " +
                         "JOIN companies ON jobs.company_id = companies.id";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            System.out.println("\n--- Applications ---");
            while (rs.next()) {
                System.out.println(rs.getInt(1) + " | " + rs.getString(2) +
                                   " applied for " + rs.getString(3) +
                                   " at " + rs.getString(4) +
                                   " | " + rs.getString(5));
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
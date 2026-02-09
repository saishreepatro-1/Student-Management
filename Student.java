
import java.sql.*;

public class Student {
    private Connection con;

    // Constructor → create connection
    public Student() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            String url = "jdbc:mysql://localhost:3306/Forjdbc"; // ← your DB name
            String user = "root";
            String pass = "sai shree12";

            System.out.println("Trying to connect...");
            con = DriverManager.getConnection(url, user, pass);

            if (con != null) {
                System.out.println("✅ Connected to DB successfully!");
            }

        } catch (Exception e) {
            System.out.println("❌ Connection Failed!");
            e.printStackTrace();   // THIS will show real problem
        }
    }


    // INSERT
    public void addStudent(int id, String name, int age, String course) {
        try {
            String sql = "INSERT INTO student VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, age);
            ps.setString(4, course);
            ps.executeUpdate();
            System.out.println("✅ Student inserted successfully.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // SHOW ALL
    public void showStudents() {
        try {
            String sql = "SELECT * FROM student";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            System.out.println("\nID\tName\tAge\tCourse");
            System.out.println("--------------------------------");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + "\t" +
                                rs.getString("name") + "\t" +
                                rs.getInt("age") + "\t" +
                                rs.getString("course")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // UPDATE
    public void updateStudent(int id, String name, int age, String course) {
        try {
            String sql = "UPDATE student SET name=?, age=?, course=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, course);
            ps.setInt(4, id);
            ps.executeUpdate();
            System.out.println("✅ Student updated successfully.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void deleteStudent(int id) {
        try {
            String sql = "DELETE FROM student WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("✅ Student deleted successfully.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

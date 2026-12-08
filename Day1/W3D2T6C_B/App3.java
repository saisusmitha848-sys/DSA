
import java.sql.*;
import java.util.*;

class App3 {
    public static void main(String[] args) {

        try {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/student", "root", "root");

            PreparedStatement ps = con.prepareStatement(
                "select * from students where student_id=?");

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Student ID: " + rs.getInt("student_id"));
                System.out.println("Name: " + rs.getString("student_name"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Department: " + rs.getString("department"));
                System.out.println("Marks: " + rs.getDouble("marks"));
            }
            else {
                System.out.println("Student Not Found!");
            }

            con.close();
        }
        catch (Exception e) {
            System.out.println("Errorrrr!!!!");
        }
    }
}


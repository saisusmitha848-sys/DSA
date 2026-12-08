
import java.sql.*;
import java.util.*;

class App4 {
    public static void main(String[] args) {

        try {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();

            System.out.print("Enter New Salary: ");
            double salary = sc.nextDouble();

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/company_db", "root", "root");

            PreparedStatement ps = con.prepareStatement(
                "update employees set salary=? where employee_id=?");

            ps.setDouble(1, salary);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Salary Updated Successfully!");
            else
                System.out.println("Employee Not Found!");

            con.close();
        }
        catch (Exception e) {
            System.out.println("Errorrrr!!!!");
        }
    }
}

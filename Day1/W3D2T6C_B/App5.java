
import java.sql.*;
import java.util.*;

class App5 {
    public static void main(String[] args) {

        try {
            Scanner sc = new Scanner(System.in);

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/inventory_db", "root", "root");

            System.out.print("Enter Product ID: ");
            int id = sc.nextInt();

            PreparedStatement ps = con.prepareStatement(
                "delete from products where product_id=?");

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            System.out.println("Affected Rows: " + rows);

            if (rows > 0)
                System.out.println("Product Deleted Successfully!");
            else
                System.out.println("Product Not Found!");

            // Display remaining products
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("select * from products");

            System.out.println("\nRemaining Products:");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("product_id") + " " +
                    rs.getString("product_name") + " " +
                    rs.getString("category") + " " +
                    rs.getDouble("price") + " " +
                    rs.getInt("quantity"));
            }

            con.close();
        }
        catch (Exception e) {
            System.out.println("Errorrrr!!!!");
        }
    }
}

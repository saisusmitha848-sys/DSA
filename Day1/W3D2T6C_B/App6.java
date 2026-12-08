
import java.sql.*;
import java.util.*;

class App6 {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/library_db", "root", "admin@123");

            int ch;
            do {
                System.out.println("\n1.Insert 2.Display 3.Search 4.Update 5.Delete 6.Available Books 0.Exit");
                ch = sc.nextInt();
                sc.nextLine();

                PreparedStatement ps;
                ResultSet rs;

                switch(ch) {
                    case 1:
                        System.out.print("Book Name: ");
                        String name = sc.nextLine();
                        System.out.print("Author: ");
                        String author = sc.nextLine();
                        System.out.print("Price: ");
                        double price = sc.nextDouble();
                        System.out.print("Copies: ");
                        int copies = sc.nextInt();

                        ps = con.prepareStatement("insert into books(book_name,author,price,available_copies) values(?,?,?,?)");
                        ps.setString(1,name);
                        ps.setString(2,author);
                        ps.setDouble(3,price);
                        ps.setInt(4,copies);
                        ps.executeUpdate();
                        System.out.println("Book Added!");
                        break;

                    case 2:
                    case 6:
                        String sql = (ch == 2) ? "select * from books" :
                            "select * from books where available_copies>0";
                        Statement st = con.createStatement();
                        rs = st.executeQuery(sql);
                        while(rs.next()) {
                            System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+
                                rs.getString(3)+" "+rs.getDouble(4)+" "+rs.getInt(5));
                        }
                        break;

                    case 3:
                        System.out.print("Enter Book ID: ");
                        int id = sc.nextInt();
                        ps = con.prepareStatement("select * from books where book_id=?");
                        ps.setInt(1,id);
                        rs = ps.executeQuery();
                        if(rs.next())
                            System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+
                                rs.getString(3)+" "+rs.getDouble(4)+" "+rs.getInt(5));
                        else
                            System.out.println("Book Not Found!");
                        break;

                    case 4:
                        System.out.print("Book ID: ");
                        id = sc.nextInt();
                        System.out.print("New Price: ");
                        price = sc.nextDouble();
                        System.out.print("Available Copies: ");
                        copies = sc.nextInt();
                        ps = con.prepareStatement("update books set price=?,available_copies=? where book_id=?");
                        ps.setDouble(1,price);
                        ps.setInt(2,copies);
                        ps.setInt(3,id);
                        System.out.println(ps.executeUpdate()>0 ? "Updated!" : "Book Not Found!");
                        break;

                    case 5:
                        System.out.print("Book ID: ");
                        id = sc.nextInt();
                        ps = con.prepareStatement("delete from books where book_id=?");
                        ps.setInt(1,id);
                        System.out.println(ps.executeUpdate()>0 ? "Deleted!" : "Book Not Found!");
                        break;
                }
            } while(ch != 0);

            con.close();
        } catch(Exception e) {
            System.out.println("Errorrrr!!!!");
        }
    }
}

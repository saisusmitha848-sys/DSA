
import java.sql.*;
import java.util.*;

class App9 {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/course_db", "root", "admin@123");

            int ch;
            do {
                System.out.println("\n1.Insert 2.Display 3.Search 4.Update Payment 5.Delete 6.Pending Fees 0.Exit");
                ch = sc.nextInt();
                sc.nextLine();

                PreparedStatement ps;
                ResultSet rs;

                switch(ch) {
                    case 1:
                        System.out.print("Student Name: ");
                        String name = sc.nextLine();
                        System.out.print("Email: ");
                        String email = sc.nextLine();
                        System.out.print("Course Name: ");
                        String course = sc.nextLine();
                        System.out.print("Course Fee: ");
                        double fee = sc.nextDouble();
                        System.out.print("Amount Paid: ");
                        double paid = sc.nextDouble();
                        sc.nextLine();

                        String status = paid >= fee ? "Completed" : "Pending";

                        ps = con.prepareStatement("insert into enrollments(student_name,email,course_name,course_fee,amount_paid,status) values(?,?,?,?,?,?)");
                        ps.setString(1,name);
                        ps.setString(2,email);
                        ps.setString(3,course);
                        ps.setDouble(4,fee);
                        ps.setDouble(5,paid);
                        ps.setString(6,status);
                        ps.executeUpdate();
                        System.out.println("Enrollment Added!");
                        break;

                    case 2:
                        Statement st = con.createStatement();
                        rs = st.executeQuery("select * from enrollments");
                        while(rs.next())
                            System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+
                                rs.getString(3)+" "+rs.getString(4)+" "+
                                rs.getDouble(5)+" "+rs.getDouble(6)+" "+rs.getString(7));
                        break;

                    case 3:
                        System.out.print("Enter Email: ");
                        email = sc.nextLine();
                        ps = con.prepareStatement("select * from enrollments where email=?");
                        ps.setString(1,email);
                        rs = ps.executeQuery();
                        if(rs.next())
                            System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+
                                rs.getString(3)+" "+rs.getString(4)+" "+
                                rs.getDouble(5)+" "+rs.getDouble(6)+" "+rs.getString(7));
                        else
                            System.out.println("Enrollment Not Found!");
                        break;

                    case 4:
                        System.out.print("Enrollment ID: ");
                        int id = sc.nextInt();
                        System.out.print("New Amount Paid: ");
                        paid = sc.nextDouble();

                        ps = con.prepareStatement("update enrollments set amount_paid=?,status=case when ? >= course_fee then 'Completed' else 'Pending' end where enrollment_id=?");
                        ps.setDouble(1,paid);
                        ps.setDouble(2,paid);
                        ps.setInt(3,id);
                        System.out.println(ps.executeUpdate()>0 ? "Payment Updated!" : "Enrollment Not Found!");
                        break;

                    case 5:
                        System.out.print("Enrollment ID: ");
                        id = sc.nextInt();
                        ps = con.prepareStatement("delete from enrollments where enrollment_id=?");
                        ps.setInt(1,id);
                        System.out.println(ps.executeUpdate()>0 ? "Deleted!" : "Enrollment Not Found!");
                        break;

                    case 6:
                        Statement s = con.createStatement();
                        rs = s.executeQuery("select * from enrollments where amount_paid < course_fee");
                        while(rs.next())
                            System.out.println(rs.getString("student_name")+" Pending: "+
                                (rs.getDouble("course_fee")-rs.getDouble("amount_paid")));
                        break;
                }
            } while(ch != 0);

            con.close();
        } catch(Exception e) {
            System.out.println("Errorrrr!!!!");
        }
    }
}

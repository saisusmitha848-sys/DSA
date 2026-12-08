
import java.sql.*;
import java.util.*;

class App10 {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/vehicle_db", "root", "admin@123");

            int ch;
            do {
                System.out.println("\n1.Register 2.Display 3.Search 4.Update Status 5.Update Charge 6.Delete Completed 0.Exit");
                ch = sc.nextInt();
                sc.nextLine();

                PreparedStatement ps;
                ResultSet rs;

                switch(ch) {
                    case 1:
                        System.out.print("Customer Name: ");
                        String name = sc.nextLine();
                        System.out.print("Vehicle Number: ");
                        String number = sc.nextLine();
                        System.out.print("Vehicle Model: ");
                        String model = sc.nextLine();
                        System.out.print("Service Type: ");
                        String type = sc.nextLine();
                        System.out.print("Service Charge: ");
                        double charge = sc.nextDouble();
                        sc.nextLine();

                        ps = con.prepareStatement("insert into vehicle_services(customer_name,vehicle_number,vehicle_model,service_type,service_charge,service_status) values(?,?,?,?,?,?)");
                        ps.setString(1,name);
                        ps.setString(2,number);
                        ps.setString(3,model);
                        ps.setString(4,type);
                        ps.setDouble(5,charge);
                        ps.setString(6,"Pending");
                        ps.executeUpdate();
                        System.out.println("Service Registered!");
                        break;

                    case 2:
                        Statement st = con.createStatement();
                        rs = st.executeQuery("select * from vehicle_services");
                        while(rs.next())
                            System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+
                                rs.getString(3)+" "+rs.getString(4)+" "+
                                rs.getString(5)+" "+rs.getDouble(6)+" "+rs.getString(7));
                        break;

                    case 3:
                        System.out.print("Vehicle Number: ");
                        number = sc.nextLine();
                        ps = con.prepareStatement("select * from vehicle_services where vehicle_number=?");
                        ps.setString(1,number);
                        rs = ps.executeQuery();
                        if(rs.next())
                            System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+
                                rs.getString(3)+" "+rs.getString(4)+" "+
                                rs.getString(5)+" "+rs.getDouble(6)+" "+rs.getString(7));
                        else
                            System.out.println("Vehicle Not Found!");
                        break;

                    case 4:
                        System.out.print("Service ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("New Status: ");
                        String status = sc.nextLine();

                        ps = con.prepareStatement("update vehicle_services set service_status=? where service_id=?");
                        ps.setString(1,status);
                        ps.setInt(2,id);
                        System.out.println(ps.executeUpdate()>0 ? "Status Updated!" : "Service Not Found!");
                        break;

                    case 5:
                        System.out.print("Service ID: ");
                        id = sc.nextInt();
                        System.out.print("New Charge: ");
                        charge = sc.nextDouble();

                        ps = con.prepareStatement("update vehicle_services set service_charge=? where service_id=?");
                        ps.setDouble(1,charge);
                        ps.setInt(2,id);
                        System.out.println(ps.executeUpdate()>0 ? "Charge Updated!" : "Service Not Found!");
                        break;

                    case 6:
                        ps = con.prepareStatement("delete from vehicle_services where service_status=?");
                        ps.setString(1,"Completed");
                        int rows = ps.executeUpdate();
                        System.out.println("Deleted Records: "+rows);
                        break;
                }
            } while(ch != 0);

            con.close();
        } catch(Exception e) {
            System.out.println("Errorrrr!!!!");
        }
    }
}


import java.sql.*;
import java.util.*;

class App7 {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hospital_db", "root", "admin@123");

            int ch;
            do {
                System.out.println("\n1.Register 2.Display 3.Search 4.Update 5.Delete 6.Doctor Search 0.Exit");
                ch = sc.nextInt();
                sc.nextLine();

                PreparedStatement ps;
                ResultSet rs;

                switch(ch) {
                    case 1:
                        System.out.print("Patient Name: ");
                        String name = sc.nextLine();
                        System.out.print("Age: ");
                        int age = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Disease: ");
                        String disease = sc.nextLine();
                        System.out.print("Doctor Name: ");
                        String doctor = sc.nextLine();
                        System.out.print("Consultation Fee: ");
                        double fee = sc.nextDouble();

                        ps = con.prepareStatement("insert into patients(patient_name,age,disease,doctor_name,consultation_fee) values(?,?,?,?,?)");
                        ps.setString(1,name);
                        ps.setInt(2,age);
                        ps.setString(3,disease);
                        ps.setString(4,doctor);
                        ps.setDouble(5,fee);
                        ps.executeUpdate();
                        System.out.println("Patient Registered!");
                        break;

                    case 2:
                        Statement st = con.createStatement();
                        rs = st.executeQuery("select * from patients");
                        while(rs.next())
                            System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+
                                rs.getInt(3)+" "+rs.getString(4)+" "+
                                rs.getString(5)+" "+rs.getDouble(6));
                        break;

                    case 3:
                        System.out.print("Patient ID: ");
                        int id = sc.nextInt();
                        ps = con.prepareStatement("select * from patients where patient_id=?");
                        ps.setInt(1,id);
                        rs = ps.executeQuery();
                        if(rs.next())
                            System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+
                                rs.getInt(3)+" "+rs.getString(4)+" "+
                                rs.getString(5)+" "+rs.getDouble(6));
                        else
                            System.out.println("Patient Not Found!");
                        break;

                    case 4:
                        System.out.print("Patient ID: ");
                        id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("New Doctor Name: ");
                        doctor = sc.nextLine();
                        System.out.print("New Fee: ");
                        fee = sc.nextDouble();
                        ps = con.prepareStatement("update patients set doctor_name=?,consultation_fee=? where patient_id=?");
                        ps.setString(1,doctor);
                        ps.setDouble(2,fee);
                        ps.setInt(3,id);
                        System.out.println(ps.executeUpdate()>0 ? "Updated!" : "Patient Not Found!");
                        break;

                    case 5:
                        System.out.print("Patient ID: ");
                        id = sc.nextInt();
                        ps = con.prepareStatement("delete from patients where patient_id=?");
                        ps.setInt(1,id);
                        System.out.println(ps.executeUpdate()>0 ? "Deleted!" : "Patient Not Found!");
                        break;

                    case 6:
                        System.out.print("Doctor Name: ");
                        doctor = sc.nextLine();
                        ps = con.prepareStatement("select * from patients where doctor_name=?");
                        ps.setString(1,doctor);
                        rs = ps.executeQuery();
                        while(rs.next())
                            System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(4));
                        break;
                }
            } while(ch != 0);

            con.close();
        } catch(Exception e) {
            System.out.println("Errorrrr!!!!");
        }
    }
}


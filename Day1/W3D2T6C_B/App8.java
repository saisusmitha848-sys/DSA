
import java.sql.*;
import java.util.*;

class App8 {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/bank_db", "root", "admin@123");

            int ch;
            do {
                System.out.println("\n1.Create Account 2.Display 3.Search 4.Deposit 5.Withdraw 0.Exit");
                ch = sc.nextInt();
                sc.nextLine();

                PreparedStatement ps;
                ResultSet rs;

                switch(ch) {
                    case 1:
                        System.out.print("Account Holder: ");
                        String name = sc.nextLine();
                        System.out.print("Account Number: ");
                        String no = sc.nextLine();
                        System.out.print("Initial Balance: ");
                        double balance = sc.nextDouble();

                        ps = con.prepareStatement("insert into accounts(account_holder,account_number,balance) values(?,?,?)");
                        ps.setString(1,name);
                        ps.setString(2,no);
                        ps.setDouble(3,balance);
                        ps.executeUpdate();
                        System.out.println("Account Created!");
                        break;

                    case 2:
                        Statement st = con.createStatement();
                        rs = st.executeQuery("select * from accounts");
                        while(rs.next())
                            System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+
                                rs.getString(3)+" "+rs.getBigDecimal(4));
                        break;

                    case 3:
                        System.out.print("Account Number: ");
                        no = sc.nextLine();
                        ps = con.prepareStatement("select * from accounts where account_number=?");
                        ps.setString(1,no);
                        rs = ps.executeQuery();
                        if(rs.next())
                            System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+
                                rs.getString(3)+" "+rs.getBigDecimal(4));
                        else
                            System.out.println("Account Not Found!");
                        break;

                    case 4:
                        System.out.print("Account Number: ");
                        no = sc.nextLine();
                        System.out.print("Deposit Amount: ");
                        double amount = sc.nextDouble();

                        if(amount <= 0) {
                            System.out.println("Invalid Amount!");
                            break;
                        }

                        ps = con.prepareStatement("update accounts set balance=balance+? where account_number=?");
                        ps.setDouble(1,amount);
                        ps.setString(2,no);
                        System.out.println(ps.executeUpdate()>0 ? "Deposit Successful!" : "Account Not Found!");
                        break;

                    case 5:
                        System.out.print("Account Number: ");
                        no = sc.nextLine();
                        System.out.print("Withdraw Amount: ");
                        amount = sc.nextDouble();

                        if(amount <= 0) {
                            System.out.println("Invalid Amount!");
                            break;
                        }

                        ps = con.prepareStatement("update accounts set balance=balance-? where account_number=? and balance>=?");
                        ps.setDouble(1,amount);
                        ps.setString(2,no);
                        ps.setDouble(3,amount);

                        int rows = ps.executeUpdate();

                        if(rows > 0)
                            System.out.println("Withdrawal Successful!");
                        else
                            System.out.println("Account Not Found or Insufficient Balance!");
                        break;
                }
            } while(ch != 0);

            con.close();
        } catch(Exception e) {
            System.out.println("Errorrrr!!!!");
        }
    }
}


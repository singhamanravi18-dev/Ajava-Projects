import java.sql.*;

public class BankOperations {

    // INSERT
    public static void insertAccount(int accNo, String name, double bal) throws Exception {
        Connection con = DBConnection.getConnection();
        CallableStatement cs = con.prepareCall("{call insertAccount(?,?,?)}");

        cs.setInt(1, accNo);
        cs.setString(2, name);
        cs.setDouble(3, bal);

        cs.execute();
        System.out.println("Account Inserted");

        con.close();
    }

    // UPDATE
    public static void updateBalance(int accNo, double bal) throws Exception {
        Connection con = DBConnection.getConnection();
        CallableStatement cs = con.prepareCall("{call updateBalance(?,?)}");

        cs.setInt(1, accNo);
        cs.setDouble(2, bal);

        cs.execute();
        System.out.println("Balance Updated");

        con.close();
    }

    // SELECT
    public static void getAccount(int accNo) throws Exception {
        Connection con = DBConnection.getConnection();
        CallableStatement cs = con.prepareCall("{call getAccount(?)}");

        cs.setInt(1, accNo);
        ResultSet rs = cs.executeQuery();

        while (rs.next()) {
            System.out.println("Account No : " + rs.getInt(1));
            System.out.println("Name       : " + rs.getString(2));
            System.out.println("Balance    : " + rs.getDouble(3));
        }

        con.close();
    }

    // DELETE
    public static void deleteAccount(int accNo) throws Exception {
        Connection con = DBConnection.getConnection();
        CallableStatement cs = con.prepareCall("{call deleteAccount(?)}");

        cs.setInt(1, accNo);
        cs.execute();

        System.out.println("Account Deleted");

        con.close();
    }
}

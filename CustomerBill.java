import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;

public class CustomerBill {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/advjava";
        String user = "root";
        String password = "Aman@18";   // change if needed

        try {
            // Load driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Create connection
            Connection con = DriverManager.getConnection(url, user, password);

            // Call stored procedure
            CallableStatement cs = con.prepareCall("{call calc_bill(?)}");
            cs.setInt(1, 2);   // customer id

            // Execute
            ResultSet rs = cs.executeQuery();

            // Display output
            while (rs.next()) {
                System.out.println("Customer ID   : " + rs.getInt("cust_id"));
                System.out.println("Customer Name : " + rs.getString("cust_name"));
                System.out.println("Units         : " + rs.getInt("units"));
                System.out.println("Total Bill    : " + rs.getDouble("total_bill"));
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

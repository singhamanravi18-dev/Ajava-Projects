import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class EcommerceApp {

    public static void main(String[] args) {

        try {
            Connection con = DBConnection.getConnection();
            Statement stmt = con.createStatement();

            // 1. Number of orders
            ResultSet rs1 = stmt.executeQuery(
                    "SELECT COUNT(order_id) AS total_orders FROM orders"
            );

            if (rs1.next()) {
                System.out.println("Total Orders: " + rs1.getInt("total_orders"));
            }

            // 2. Number of products
            ResultSet rs2 = stmt.executeQuery(
                    "SELECT COUNT(product_id) AS total_products FROM product"
            );

            if (rs2.next()) {
                System.out.println("Total Products: " + rs2.getInt("total_products"));
            }

            // 3. Who ordered which product
            ResultSet rs3 = stmt.executeQuery(
                    "SELECT c.customer_name, p.product_name, o.quantity " +
                            "FROM orders o " +
                            "JOIN customer c ON o.customer_id = c.customer_id " +
                            "JOIN product p ON o.product_id = p.product_id"
            );

            System.out.println("\nCustomer Orders:");
            System.out.println("----------------");

            while (rs3.next()) {
                System.out.println(
                        rs3.getString("customer_name") + " ordered " +
                                rs3.getString("product_name") +
                                " (Qty: " + rs3.getInt("quantity") + ")"
                );
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

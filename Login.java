package Quiz;

import java.sql.*;
import java.util.Scanner;

public class Login {


    public static String doLogin () {


        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Roll Number (24CSE___): ");
        String roll = sc.next();

        // format check
        if (!roll.startsWith("24CSE")) {
            System.out.println("Invalid Roll Format!");
            return null;
        }

        System.out.println("Enter Password: ");
        String pass = sc.next();

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "select * from student where rollno=? and password=?"
            );

            ps.setString(1, roll);
            ps.setString(2, pass);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Login Success!\n");
                return roll;
            } else {
                System.out.println("Invalid Login!");
                return null;
            }

        } catch (Exception e) {
            System.out.println(e);
        }

        return null;
    }
}
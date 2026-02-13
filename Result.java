package Quiz;

import java.sql.*;

public class Result {

    public static void showResult(String roll, int marks) {

        try {
            Connection con = DBConnection.getConnection();

            // insert result
            PreparedStatement ps = con.prepareStatement(
                    "insert into result values(?,?)"
            );

            ps.setString(1, roll);
            ps.setInt(2, marks);

            ps.executeUpdate();

            System.out.println("===== RESULT =====");
            System.out.println("Marks: "+marks+"/5");

            // show answer key
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                    "select qid, correct from questions"
            );

            System.out.println("\nAnswer Key:");

            while(rs.next()) {
                System.out.println(
                        "Q"+rs.getInt(1)+
                                " -> "+rs.getInt(2)
                );
            }

        } catch(Exception e) {
            System.out.println(e);
        }
    }
}
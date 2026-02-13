package Quiz;



import java.sql.*;
import java.util.Scanner;

public class Quiz {

    public static int startQuiz() {

        int marks = 0;

        try {
            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("select * from questions");

            Scanner sc = new Scanner(System.in);

            int qno = 1;

            while(rs.next()) {

                System.out.println("Q"+qno+": "
                        + rs.getString("question"));

                System.out.println("1. "+rs.getString("op1"));
                System.out.println("2. "+rs.getString("op2"));
                System.out.println("3. "+rs.getString("op3"));
                System.out.println("4. "+rs.getString("op4"));

                System.out.print("Your Answer: ");
                int ans = sc.nextInt();

                if(ans == rs.getInt("correct")) {
                    marks++;
                }

                qno++;
                System.out.println();
            }

        } catch(Exception e) {
            System.out.println(e);
        }

        return marks;
    }
}
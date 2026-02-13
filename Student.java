import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Student {
    public static void main(String[] args) {
        Student s = new Student();
        s.showStudents();
    }


    Scanner sc = new Scanner(System.in);


    // ADD STUDENT
    public void addStudent() {
        try {
            Connection con = Main.getConnection();
            String sql = "INSERT INTO student(name, age, course) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            System.out.print("Enter name: ");
            String name = sc.next();

            System.out.print("Enter age: ");
            int age = sc.nextInt();

            System.out.print("Enter course: ");
            String course = sc.next();

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, course);

            ps.executeUpdate();
            System.out.println("Student added successfully!");

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // SHOW ALL STUDENTS
    public void showStudents() {
        try {
            Connection con = Main.getConnection();
            String sql = "SELECT * FROM student";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            System.out.println("\nID\tName\tAge\tCourse");
            System.out.println("--------------------------------");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + "\t" +
                                rs.getString("name") + "\t" +
                                rs.getInt("age") + "\t" +
                                rs.getString("course")
                );
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // UPDATE STUDENT
    public void updateStudent() {
        try {
            Connection con = Main.getConnection();
            String sql = "UPDATE student SET name=?, age=?, course=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            System.out.print("Enter student ID to update: ");
            int id = sc.nextInt();

            System.out.print("Enter new name: ");
            String name = sc.next();

            System.out.print("Enter new age: ");
            int age = sc.nextInt();

            System.out.print("Enter new course: ");
            String course = sc.next();

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, course);
            ps.setInt(4, id);

            int rows = ps.executeUpdate();
            if (rows > 0)
                System.out.println("Student updated successfully!");
            else
                System.out.println("Student not found!");

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE STUDENT
    public void deleteStudent() {
        try {
            Connection con = Main.getConnection();
            String sql = "DELETE FROM student WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            System.out.print("Enter student ID to delete: ");
            int id = sc.nextInt();

            ps.setInt(1, id);
            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Student deleted successfully!");
            else
                System.out.println("Student not found!");

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

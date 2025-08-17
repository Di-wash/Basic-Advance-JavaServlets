package ExampleQuestionsExamination.Database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class ViewStudent {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/bca";
        String user = "root";
        String password = "123diwash!@#";
        try{
//            loading driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            //creating connection
            Connection connection = DriverManager.getConnection(url, user, password);

            Statement statement = connection.createStatement();
            ResultSet rs = statement.executeQuery("SELECT * FROM students");

            System.out.println("ID\tNAME\tMARKS");

            while (rs.next()){
                System.out.println(rs.getInt("id") + "\t" + rs.getString("name") + "\t" + rs.getInt("marks"));
            }
            connection.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

package ExampleQuestionsExamination.Database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import static java.lang.Class.forName;

public class InsertStudent {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/bca";
        String user = "root";
        String password = "123diwash!@#";

        try {
            //Loading Driver--> Step 1
            Class.forName("com.mysql.cj.jdbc.Driver");

            //creating connection
            Connection conn = DriverManager.getConnection(url, user, password);

            //Creating Queries
            String query = "INSERT INTO students (name, marks) VALUES (?,?) ";

            PreparedStatement preparedStatement = conn.prepareStatement(query);
            preparedStatement.setString(1,"Diwash");
            preparedStatement.setInt(2, 90);

            int rows = preparedStatement.executeUpdate();
            System.out.println(rows + " rows Inserted!!");

            conn.close();

        }catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
